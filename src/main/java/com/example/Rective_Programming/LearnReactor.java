package com.example.Rective_Programming;

import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.springframework.stereotype.Component;
import reactor.core.publisher.BaseSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.SignalType;

import java.time.Duration;

@Component
@Slf4j
public class LearnReactor {

    public void learnReactor(){

//        Flux<String> fruits = Flux.just("Apple","Banana")
//                .map(fruit->{
//                    if(fruit.equals("Apple")) throw  new RuntimeException("No like apple");
//                    return fruit;
//                });

        Flux<String> flux = Flux.interval(Duration.ofSeconds(1))
                        .map(tick -> "tick:"+tick);

        flux.subscribe(
                item -> {
                    log.info("Processing: {}", item);
                },

                err ->{
                  log.error("onError", err);
                },

                ()->{
                    log.info("onComplete");
                }
        );

        //if you want to handle backpressure and all use this down otherwise use above
//        flux.subscribe(new BaseSubscriber<String>(){
//            @Override
//            protected void hookOnSubscribe(Subscription subscription) {
//                log.info("hookOnSubscribe");
//                request(1);
//            }
//
//            @Override
//            protected void hookOnNext(String value) {
//                log.info("processing: {}", value);
//                if(value.equals("Apple")) cancel();
//                request(1);
//            }
//
//            @Override
//            protected void hookOnComplete() {
//                log.info("hookOnComplete");
//            }
//
//            @Override
//            protected void hookOnError(Throwable throwable) {
//                log.info("hookOnError{}", throwable.getMessage(), throwable);
//            }
//
//            @Override
//            protected void hookOnCancel() {
//                log.info("hookOnCancel");
//            }
//
//            @Override
//            protected void hookFinally(SignalType type) {
//                log.info("hookFinally");
//            }
//        });

//        fruits.subscribe(
//                new Subscriber<>() {
//                    Subscription subscription;
//                    @Override
//                    public void onSubscribe(Subscription s) {
//                        subscription = s;
//                        log.info("onSubscribe");
//                        s.request(1);
//                    }
//
//                    @Override
//                    public void onNext(String s) {
//                        log.info("fruit: {}", s);
//                        subscription.request(1);
//                    }
//
//                    @Override
//                    public void onError(Throwable throwable) {
//                        log.error("onError {}", throwable.getMessage());
//                    }
//
//                    @Override
//                    public void onComplete() {
//                        log.info("onComplete");
//                    }
//                }
//        );
    }
}
