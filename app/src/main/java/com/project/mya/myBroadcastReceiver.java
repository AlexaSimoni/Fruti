package com.project.mya;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.widget.Toast;

public class myBroadcastReceiver extends BroadcastReceiver {
    String phone_number, message;
    FragListener6 listener;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            SmsMessage[] sm = Telephony.Sms.Intents.getMessagesFromIntent(intent);
            for (SmsMessage asm : sm) {
                phone_number = asm.getDisplayOriginatingAddress();
                if (phone_number.contains(listener.getHELP_NO())) {
                    message = asm.getDisplayMessageBody();
                    Toast.makeText(context, "(Help_desk):"+ phone_number+ "\n" + message, Toast.LENGTH_LONG).show();

                }
                else {
                    message = asm.getDisplayMessageBody();
                    Toast.makeText(context, phone_number + "\n" + message, Toast.LENGTH_LONG).show();
                }

            }

        }
    }
    public interface FragListener6 {
        public String getHELP_NO();
    }

}
