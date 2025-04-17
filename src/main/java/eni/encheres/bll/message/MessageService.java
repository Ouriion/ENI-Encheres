package eni.encheres.bll.message;

import eni.encheres.bo.Message;

import java.util.List;

public interface MessageService {
    Message getMessageById(long id);
    List<Message> getAllMessages();
    List<Message> getMessagesByRecipient(long recipientId);
    List<Message> getMessagesBySender(long senderId);
    int getCountToReadByRecipient(long recipientId);
    void setLu(long idMessage);
    void sendMessage(Message newMessage);
}
