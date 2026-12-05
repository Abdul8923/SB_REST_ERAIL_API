package in.ashokit._1rest_erail_api.request;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;
import org.springframework.scheduling.support.SimpleTriggerContext;
@Data
@XmlRootElement
public class Passenger {
    private String fname;
    private String lname;
    private String from;
    private String to;
    private String trainNum;
    private String doj;
}
