package salamatov.springboot_lr5.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    /** Уникальный идентификатор сообщения. */
    @NotBlank
    @Size(max = 32)
    private String uid;

    /** Уникальный идентификатор операции. */
    @NotBlank
    @Size(max = 32)
    private String operationUid;

    /** Имя системы отправителя. */
    private Systems systemName;

    /** Время создания запроса. */
    @NotBlank
    private String systemTime;

    /** Наименование ресурса. */
    private String source;

    /** Должность сотрудника. */
    private Positions position;

    /** Оклад сотрудника. */
    private Double salary;

    /** Коэффициент премии. */
    private Double bonus;

    /** Количество отработанных дней. */
    private Integer workDays;

    /** Время получения запроса первым сервисом в миллисекундах с начала эпохи Unix. */
    private Long receivedAtService1;

    /** Уникальный идентификатор коммуникации. */
    @Min(1)
    @Max(100000)
    private int communicationId;

    /** Уникальный идентификатор шаблона. */
    private int templateId;

    /** Код продукта. */
    private int productCode;

    /** СМС-код. */
    private int smsCode;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}