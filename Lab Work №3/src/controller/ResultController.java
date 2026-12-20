package controller;

import domain.ResultVersion;
import repository.ResultRepository;
import security.Security;

// Контроллер принимает запрос и передает его на обработку
public class ResultController {

    private final ResultUpdater resultUpdater;

    public ResultController(ResultUpdater resultUpdater) {
        this.resultUpdater = resultUpdater;
    }

    public void updateResult(
            int resultId,
            int statusId,
            String comment,
            String groupCode
    ) {
        resultUpdater.update(
                resultId,
                statusId,
                comment,
                groupCode
        );
    }

    // Абстракция бизнес-операции
    public interface ResultUpdater {
        void update(
                int resultId,
                int statusId,
                String comment,
                String groupCode
        );
    }
}

// Внутренняя реализация бизнес-операции API
class DefaultResultUpdater implements ResultController.ResultUpdater {

    private final ResultRepository.Reader reader;
    private final ResultRepository.Writer writer;
    private final Security security;

    public DefaultResultUpdater(
            ResultRepository.Reader reader,
            ResultRepository.Writer writer,
            Security security
    ) {
        this.reader = reader;
        this.writer = writer;
        this.security = security;
    }

    @Override
    public void update(
            int resultId,
            int statusId,
            String comment,
            String groupCode
    ) {
        if (!security.hasEditAccess(resultId, groupCode)) {
            throw new SecurityException("Недостаточно прав для изменения мероприятия");
        }

        ResultVersion result = reader.findById(resultId);
        result.update(statusId, comment);

        writer.save(result);
    }
}
