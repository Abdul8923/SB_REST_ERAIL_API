package in.ashokit._1rest_erail_api.response;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement
public class Ticket {
    private Integer ticketId;
    private String from;
    private String to;
    private String tktcost;
    private String trainNum;
    private String status;

}
