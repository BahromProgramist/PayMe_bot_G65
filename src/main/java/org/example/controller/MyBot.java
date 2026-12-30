package org.example.controller;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    private MainController mainController = new MainController();


    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage()){

            Message message = update.getMessage();
            if (message.hasText()){
                SendMessage sendMessage = mainController.textHandler(message);
                send(sendMessage);
            }


        } else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String callBack = callbackQuery.getData();
            System.out.println(callbackQuery.getData());

            if (callBack.equals("check_callback")){
                SendDocument sendDocument = mainController.createPdf(callbackQuery.getFrom().getId());
                send(sendDocument);

            }else {
                SendMessage sendMessage = mainController.callbackHandler(callBack, callbackQuery.getFrom().getId());
                send(sendMessage);
            }

        }
    }


    public void send(Object message ){
        try {

            if (message instanceof SendMessage sendMessage){
                execute(sendMessage);
            } else if (message instanceof SendDocument sendDocument) {
                execute(sendDocument);
            }

        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }






















    @Override
    public String getBotUsername() {
        return "@g65_firstelegram_bot";
    }


    @Override
    public String getBotToken() {
        return "9036248883:AAE3k1TJehg2vCIz7CQGSIjZF2H_sH89F_M";
    }
}
