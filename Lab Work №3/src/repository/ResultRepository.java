package repository;

import domain.ResultVersion;
import java.util.HashMap;
import java.util.Map;

// Интерфейс получения данных
interface ResultReader {
    ResultVersion findById(int resultId);
}

// Интерфейс сохранения данных
interface ResultWriter {
    void save(ResultVersion result);
}

public class ResultRepository {

    // Реализация чтения и записи в памяти
    public static class InMemoryResultRepository
            implements ResultReader, ResultWriter {

        private final Map<Integer, ResultVersion> results = new HashMap<>();

        @Override
        public ResultVersion findById(int resultId) {
            ResultVersion result = results.get(resultId);

            if (result == null) {
                throw new IllegalArgumentException("Мероприятие не найдено");
            }

            return result;
        }

        @Override
        public void save(ResultVersion result) {
            results.put(result.getId(), result);
        }
    }

    // Альтернативная реализация тех же интерфейсов
    public static class TestResultRepository
            implements ResultReader, ResultWriter {

        private final Map<Integer, ResultVersion> results = new HashMap<>();

        @Override
        public ResultVersion findById(int resultId) {
            ResultVersion result = results.get(resultId);

            if (result == null) {
                throw new IllegalArgumentException("Мероприятие не найдено");
            }

            return result;
        }

        @Override
        public void save(ResultVersion result) {
            results.put(result.getId(), result);
        }
    }

    // Публичные типы интерфейсов для использования другими пакетами
    public interface Reader {
        ResultVersion findById(int resultId);
    }

    public interface Writer {
        void save(ResultVersion result);
    }
}
