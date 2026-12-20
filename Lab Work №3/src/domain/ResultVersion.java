package domain;

public class ResultVersion {

    private final int id;
    private final int resultId;
    private final int versionPlanId;

    private int statusId;
    private String comment;

    public ResultVersion(
            int id,
            int resultId,
            int versionPlanId,
            int statusId,
            String comment
    ) {
        this.id = id;
        this.resultId = resultId;
        this.versionPlanId = versionPlanId;
        this.statusId = statusId;
        this.comment = validateComment(comment);
    }

    public void update(int newStatusId, String newComment) {
        this.statusId = newStatusId;
        this.comment = validateComment(newComment);
    }

    private String validateComment(String comment) {
        if (comment == null || comment.isBlank()) {
            throw new IllegalArgumentException(
                    "Комментарий не может быть пустым"
            );
        }

        return comment;
    }

    public int getId() {
        return id;
    }

    public int getStatusId() {
        return statusId;
    }

    public String getComment() {
        return comment;
    }
}
