package salamatov.springboot_lr5.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {

    /** Уникальный идентификатор сообщения. */
    private String uid;

    /** Уникальный идентификатор операции. */
    private String operationUid;

    /** Время формирования ответа. */
    private String systemTime;

    /** Код результата обработки запроса. */
    private Codes code;

    /** Размер годовой премии сотрудника. */
    private Double annualBonus;

    /** Код ошибки. */
    private ErrorCodes errorCode;

    /** Сообщение об ошибке. */
    private ErrorMessages errorMessage;
    public void setError(ErrorCodes errorCode, ErrorMessages errorMessage) {
        this.code = Codes.FAILED;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
}
