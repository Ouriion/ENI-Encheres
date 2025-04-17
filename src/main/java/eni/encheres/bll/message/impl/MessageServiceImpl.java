package eni.encheres.bll.message.impl;

import eni.encheres.bll.message.MessageService;
import eni.encheres.bo.Message;
import eni.encheres.dao.messages.MessageDAO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    private final MessageDAO messageDAO;

    public MessageServiceImpl(MessageDAO messageDAO) {
        this.messageDAO = messageDAO;
    }

    @Override
    public Message getMessageById(long id) {
        return messageDAO.read(id);
    }

    @Override
    public List<Message> getAllMessages() {
        return messageDAO.findAll();
    }

    @Override
    public List<Message> getMessagesByRecipient(long recipientId) {
        return messageDAO.findAllByRecipient(recipientId);
    }

    @Override
    public List<Message> getMessagesBySender(long senderId) {
        return messageDAO.findAllBySender(senderId);
    }

    @Override
    public int getCountToReadByRecipient(long recipientId) {
        return messageDAO.findMessageToReadByRecipient(recipientId);
    }

    @Override
    public void setLu(long idMessage) {
        messageDAO.updateMessageLu(idMessage);
    }

    @Override
    public void sendMessage(Message newMessage) {
        messageDAO.insertMessage(newMessage);
    }
}
