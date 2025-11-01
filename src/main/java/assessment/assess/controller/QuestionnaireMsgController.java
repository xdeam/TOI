package assessment.assess.controller;

import core.model.SystemMessage;
import core.model.User;
import core.msg.messager.TemporalMsgs;
import core.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class QuestionnaireMsgController {
    @Autowired
    private TemporalMsgs temporalMsgs;
    private String SUCCESS = "1";

    @RequestMapping("/ass/sendTsM")
    public String sendTsMessage(String msg, int receiveid) {
        if (msg != null) {

            User sender = Utils.getUser();
            SystemMessage message = new SystemMessage(SystemMessage.SystemMessageType_questionNair, sender, receiveid, msg);
            System.out.println(temporalMsgs == null);
            temporalMsgs.sendMessage(message);
        }
        return SUCCESS;
    }

    @RequestMapping("/ass/sendSsm")
    public String sendSsMessage(String msg, String rids) {
        if (msg == null || rids == null || rids.isEmpty()) {
            return SUCCESS;
        }

        String[] rs = rids.split(";");
        List<Integer> receiverIds = new ArrayList<>(rs.length);
        for (String r : rs) {
            if (r != null && !r.isEmpty()) {
                receiverIds.add(Integer.parseInt(r));
            }
        }

        if (receiverIds.isEmpty()) {
            return SUCCESS;
        }

        User sender = Utils.getUser();
        int size = receiverIds.size();
        for (int i = 0; i < size; i++) {
            int receiveid = receiverIds.get(i);
            int senderid = receiverIds.get((i + 1) % size);
            SystemMessage message = new SystemMessage(SystemMessage.SystemMessageType_questionNair, sender, receiveid, msg + senderid);
            System.out.println(receiveid + "-----" + senderid + "----" + msg);
            temporalMsgs.sendMessage(message);
        }

        return SUCCESS;

    }


}
