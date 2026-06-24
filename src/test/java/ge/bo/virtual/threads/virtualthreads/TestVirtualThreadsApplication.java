package ge.bo.virtual.threads.virtualthreads;

import org.springframework.boot.SpringApplication;

public class TestVirtualThreadsApplication {

    static void main(String[] args) {
        SpringApplication.from(VirtualThreadsApplication::main).with(TestcontainersConfiguration.class).run(args);
    }
}
