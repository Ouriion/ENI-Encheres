package eni.encheres.dao.messages;

import eni.encheres.bo.Message;
import eni.encheres.dao.Dao;

import java.util.List;

public interface MessageDAO extends Dao<Message> {
    @Override
    Message read(long id);
    @Override
    List<Message> findAll();
    List<Message> findAllByRecipient(long recipientId);
    List<Message> findAllBySender(long senderId);
    int findMessageToReadByRecipient(long recipientId);
    void updateMessageLu(long idMessage);
    void insertMessage(Message message);
}
