package pe.com.pragma.r2dbc;

import org.reactivecommons.utils.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;
import pe.com.pragma.model.rol.Rol;
import pe.com.pragma.model.user.User;
import pe.com.pragma.model.user.gateways.UserRepository;
import pe.com.pragma.r2dbc.entity.UserEntity;
import pe.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public class UserReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        User,
        UserEntity,
        Long,
        UserReactiveRepository
        > implements UserRepository
{


    private static final Logger log = LoggerFactory.getLogger(UserReactiveRepositoryAdapter.class);

    @Autowired
    private final TransactionalOperator txOperator;


    private final RolReactiveRepository rolReactiveRepository;

    public UserReactiveRepositoryAdapter(UserReactiveRepository userReactiveRepository, ObjectMapper mapper, ReactiveTransactionManager transactionManager,RolReactiveRepository rolReactiveRepository) {
        super(userReactiveRepository, mapper, d->mapper.map(d,User.class));
        this.txOperator = TransactionalOperator.create(transactionManager);
        this.rolReactiveRepository = rolReactiveRepository;
    }


    @Override
    public Mono<User> saveUser(User user) {
        UserEntity entity = mapper.map(user, UserEntity.class);
        Long uniqueId = user != null && user.getRol() != null ? user.getRol().getUniqueId() : null;
        entity.setUniqueId(uniqueId);

        return repository.save(entity)
                .flatMap(saved -> {
                    User mapped = mapper.map(saved, User.class);
                    if(saved.getUniqueId() != null){
                        return rolReactiveRepository.findById(saved.getUniqueId())
                                .map(rolEntity -> {
                                    mapped.setRol(mapper.map(rolEntity, Rol.class));
                                    return mapped;
                                });
                    }
                    return Mono.just(mapped);
                })
                .as(txOperator::transactional);
    }

    @Override
    public Mono<User> getUserByEmail(String email) {
        User user = new User();
        user.setEmail(email);
        return findByExample(user).next();
    }

    @Override
    public Mono<User> getUserById(String identityDocument) {
        return null;
    }

    @Override
    public Flux<User> getAllUsers() {
        return null;
    }

    @Override
    public Mono<Void> deleteUserById(String identityDocument) {
        return null;
    }

}
