package com.home.gulov.contract.service;

import lombok.Builder;

import java.util.List;

@Builder
public record RequestBlock(List<String> numbers,
                           String clientInn,
                           String blockReason,
                           String clientId,
                           Type type,
                           Kind kind) {

    public static enum Type {
        /*
         * Блокировка
         */
        BLOCKING(1),

        /*
         * Разблокировка
         */
        UNBLOCKING(2);

        private final int id;

        private Type(int id) {
            this.id = id;
        }

        public static Type of(int id) {
            return switch (id) {
                case 1 -> BLOCKING;
                case 2 -> UNBLOCKING;
                default -> throw new IllegalArgumentException(String.format("Неверный тип запроса - %s", id));
            };
        }
    }

    public static enum Kind {

        /*
         * Жесткая
         */
        HARD(1),

        /*
         * Мягкая
         */
        SOFT(2),

        /*
         * Знай своего клиента
         */
        CUSTOMER(3);

        private final int id;

        private Kind(int id) {
            this.id = id;
        }

        public static Kind of(int id) {
            return switch (id) {
                case 1 -> HARD;
                case 2 -> SOFT;
                case 3 -> CUSTOMER;
                default -> throw new IllegalArgumentException(String.format("Неверный вид блокировки - %s", id));
            };
        }
    }
}
