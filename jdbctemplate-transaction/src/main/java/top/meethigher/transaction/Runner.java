package top.meethigher.transaction;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Component
public class Runner implements CommandLineRunner {

    @Resource
    private JdbcTemplate firstJdbcTemplate;
    @Resource
    private JdbcTemplate secondJdbcTemplate;
    @Resource
    private PlatformTransactionManager chainedTransactionManager;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(String... args) throws Exception {
        firstJdbcTemplate.update("create table record(id varchar)");
//        int i = 1 / 0;
//        secondJdbcTemplate.update("create table record(id varchar)");
    }
}
