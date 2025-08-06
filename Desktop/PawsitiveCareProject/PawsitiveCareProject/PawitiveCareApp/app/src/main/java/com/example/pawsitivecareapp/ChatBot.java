package com.example.pawsitivecareapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;

import com.example.pawsitivecareapp.Database.QADao;
import com.example.pawsitivecareapp.Database.QAModel;

import java.util.List;

public class ChatBot extends AppCompatActivity {

    private QADao qaDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_bot);
        ImageButton sendButton = findViewById(R.id.sendButton);
        sendButton.setOnClickListener(this::onSendButtonClicked);

        qaDao = new QADao(ChatBot.this);

        // Insert sample data
        qaDao.insertQA("Hello,Hai,Hi,Hey", "Hi there!");
        qaDao.insertQA("Bye,Bie", "See you later! If you ever need advice or just want to chat, I'll be here. Stay fit and happy, goodbye!");
        qaDao.insertQA("How are you?", "I'm fine, thank you!");
        qaDao.insertQA("What is Your Name ", "I am a simple chatbot!!");
        qaDao.insertQA("What should I do if my pet has a skin rash?", "If your pet has a skin rash, it's important to first determine the cause. Rashes can be caused by allergies, infections, or parasites. Consult a veterinarian for proper diagnosis and treatment. A diet rich in omega-3 fatty acids can help soothe inflamed skin.");
        qaDao.insertQA("How can I help my pet with digestive issues?", "For pets with digestive issues, consider feeding them easily digestible foods such as chicken and rice, or a veterinarian-approved pet food for sensitive stomachs. Avoid rich, fatty, or spicy foods and provide plenty of fresh water.");
        qaDao.insertQA("My pet is overweight, what should I feed it?", "For an overweight pet, it's essential to provide a balanced, lower-calorie diet with high-quality protein and fiber to promote weight loss. Ensure the pet gets regular exercise and consult a veterinarian for an appropriate feeding plan.");
        qaDao.insertQA("How can I treat my pet's dry coat?", "For pets with dry coats, ensure they are on a diet that includes essential fatty acids, such as omega-3 and omega-6. Consider adding fish oil or flaxseed to their food and avoid bathing them too often, which can strip their natural oils.");
        qaDao.insertQA("What can I do if my pet has allergies?", "If your pet has allergies, a hypoallergenic diet may help manage symptoms. Look for foods that contain limited ingredients to avoid allergens. Regular grooming can also help reduce allergic reactions.");
        qaDao.insertQA("What should I feed my pet with arthritis?", "For pets with arthritis, a diet that includes glucosamine and chondroitin can help support joint health. Omega-3 fatty acids from fish oils may also help reduce inflammation. Regular, low-impact exercise is recommended.");
        qaDao.insertQA("How do I care for a diabetic pet?", "For a diabetic pet, it's important to maintain a consistent diet with a low glycemic index. Feed them high-quality protein with moderate carbohydrates and avoid sugary treats. Regular insulin injections may be required as per the vet's instructions.");
        qaDao.insertQA("My pet has a urinary tract infection, what should I feed it?", "For pets with urinary tract infections (UTIs), a diet with increased moisture content, such as wet food or specially formulated urinary health diets, is recommended. Avoid feeding salty or high-oxalate foods. Consult a vet for treatment.");
        qaDao.insertQA("How can I manage my pet's dental health?", "For dental health, provide your pet with dental chews, regular tooth brushing, and a balanced diet with added fiber. There are special diets designed to help reduce plaque and tartar buildup.");
        qaDao.insertQA("What should I feed my pet with kidney disease?", "For pets with kidney disease, a low-protein, low-phosphorus diet is essential. Specialized kidney diets are available that help support kidney function and reduce the workload on the kidneys. Ensure they stay hydrated by offering plenty of water.");
        qaDao.insertQA("How can I help my pet with heart disease?", "For pets with heart disease, a diet with reduced sodium and added taurine and L-carnitine can help support heart health. Omega-3 fatty acids and proper weight management are also beneficial.");
        qaDao.insertQA("What should I do if my pet is suffering from diarrhea?", "If your pet has diarrhea, provide a bland diet such as boiled chicken and rice, and avoid giving them regular food until the diarrhea subsides. If it continues for more than a couple of days, consult a vet. Ensure they stay hydrated.");
        qaDao.insertQA("How can I support my senior pet's health?", "For senior pets, a diet that includes joint support (glucosamine, chondroitin), higher-quality protein, and antioxidants is essential. Senior-specific foods often address age-related issues like mobility, heart health, and kidney function.");
        qaDao.insertQA("What can I do for my pet with allergies?", "If your pet has allergies, consider feeding them a hypoallergenic diet that contains novel proteins (like duck or venison) and limited ingredients. Ensure their environment is free from allergens like dust or pollen and keep them on regular flea prevention.");
        qaDao.insertQA("How can I help my pet with ear infections?", "Ear infections in pets can be caused by bacteria, yeast, or allergies. Keep their ears clean and dry, and use vet-recommended ear drops. A balanced diet with omega-3 fatty acids and probiotics can help boost their immune system.");
        qaDao.insertQA("What should I feed my pet with a weak immune system?", "For pets with a weak immune system, feed them a nutrient-rich diet that includes antioxidants (like vitamin C and E), omega-3 fatty acids, and high-quality proteins. Consider adding probiotics to improve gut health.");
        qaDao.insertQA("How can I help my pet with flea allergies?", "For pets with flea allergies, a hypoallergenic diet can help reduce inflammation, along with regular flea prevention treatments. Omega-3 fatty acids and anti-inflammatory foods may help soothe the skin.");
        qaDao.insertQA("What can I feed my pet with pancreatitis?", "For pets with pancreatitis, feed them a low-fat diet with easily digestible foods like boiled chicken and rice or a veterinarian-recommended diet for pancreatic health. Avoid feeding fatty or rich foods.");
        qaDao.insertQA("How do I manage my pet's hyperthyroidism?", "For pets with hyperthyroidism, a specialized diet low in iodine may help manage the condition. Medications or surgery may be required, so consult a vet for proper treatment and feeding advice.");
        qaDao.insertQA("What is the best diet for pets with epilepsy?", "For pets with epilepsy, a high-quality, balanced diet with added omega-3 fatty acids (from fish oil) can help support brain health. Some studies suggest ketogenic diets may reduce the frequency of seizures, but consult a vet before making changes.");
        qaDao.insertQA("How can I support my pet's liver health?", "For pets with liver disease, a diet that is low in copper, high in antioxidants, and easily digestible is essential. Specially formulated liver support foods are available. Ensure the pet stays hydrated.");
        qaDao.insertQA("What should I feed my pet with inflammatory bowel disease?", "For pets with inflammatory bowel disease (IBD), feed them a diet with highly digestible protein sources and low-fat content. Limited ingredient diets and prescription diets designed for gastrointestinal health may help manage IBD.");
        qaDao.insertQA("How can I help my pet with thyroid issues?", "For pets with thyroid issues, ensure they receive a balanced diet. For hypothyroidism, high-quality protein and vitamins are important, while hyperthyroidism may require iodine-restricted food. Consult your vet for a specific feeding plan.");
        qaDao.insertQA("How can I support my pet's eye health?", "To support your pet's eye health, feed them a diet rich in antioxidants like vitamin A, vitamin C, and zinc. Some eye health supplements are available that help support vision and prevent age-related eye problems.");
        qaDao.insertQA("What should I do for my pet with gastrointestinal problems?", "For pets with gastrointestinal issues, a bland diet like boiled chicken and rice is recommended until they recover. Once stabilized, consider a specialized diet for sensitive stomachs or gastrointestinal health.");
        qaDao.insertQA("How can I help my pet's urinary tract health?", "For pets with urinary tract issues, feed them a diet with high moisture content (wet food) and low levels of magnesium and phosphorus. There are specially formulated urinary health diets available that help support bladder and kidney function.");
        qaDao.insertQA("What is the best diet for pets with cancer?", "For pets with cancer, a high-quality protein diet with balanced fats and carbohydrates is essential. Omega-3 fatty acids and antioxidants like vitamin E and C can help reduce inflammation and improve overall health.");
        qaDao.insertQA("How can I help my pet with a weakened appetite?", "If your pet is not eating well, consider offering them highly palatable foods like canned food or homemade meals. Warming food slightly can make it more appealing. Consult your vet for appetite stimulants if needed.");
        qaDao.insertQA("What should I feed my pet with a heart condition?", "For pets with heart conditions, a low-sodium diet with high-quality protein is important. Omega-3 fatty acids (from fish oil) can support heart function, and maintaining a healthy weight is crucial.");
        qaDao.insertQA("How can I help my pet with respiratory issues?", "For pets with respiratory issues, feed them a balanced diet and ensure they maintain a healthy weight. A diet rich in antioxidants can help support their immune system, and avoiding environmental irritants will aid in their recovery.");
        qaDao.insertQA("What is the best diet for a pregnant pet?", "Pregnant pets need a diet that is higher in calories, protein, and essential nutrients. Look for specially formulated diets for pregnant or nursing pets to ensure they receive the nutrients needed for healthy growth and development.");
        qaDao.insertQA("How can I prevent my pet from getting worms?", "To prevent worms, ensure your pet is on a regular deworming schedule as recommended by your vet. A high-quality diet that supports the immune system can help prevent intestinal infections. Regular vet check-ups are also essential.");
        qaDao.insertQA("How can I help my pet's joints?", "To support joint health, feed your pet a diet rich in glucosamine and chondroitin. Omega-3 fatty acids can help reduce inflammation. If your pet is older or has joint problems, consider adding joint supplements or feeding a senior-specific diet.");
        qaDao.insertQA("What is the best diet for a pet with liver failure?", "For pets with liver failure, a low-protein, low-phosphorus diet is recommended. Specially formulated liver support foods are available that help manage the disease and reduce the workload on the liver.");
        qaDao.insertQA("How can I support my pet's mental health?", "To support your pet's mental health, provide them with a balanced diet that includes brain-boosting nutrients like omega-3 fatty acids. Regular exercise, mental stimulation, and maintaining a consistent routine can help reduce anxiety and stress.");


    }

    public void onSendButtonClicked(View view) {
        EditText inputEditText = findViewById(R.id.inputEditText);
        String userInput = inputEditText.getText().toString().trim().toLowerCase();
        String chatbotResponse = getResponse(userInput);

        // Add user message
        addUserMessage(userInput);

        // Add chatbot message
        addChatbotMessage(chatbotResponse);

        // Clear the input field
        inputEditText.setText("");
    }


    private void addUserMessage(String message) {
        LinearLayout chatContainer = findViewById(R.id.chatContainer);
        CardView userCard = createUserCard(message);
        chatContainer.addView(userCard);
    }

    private void addChatbotMessage(String message) {
        LinearLayout chatContainer = findViewById(R.id.chatContainer);
        CardView chatbotCard = createChatbotCard(message);
        chatContainer.addView(chatbotCard);
    }

    private CardView createUserCard(String message) {
        CardView cardView = new CardView(this);
        cardView.setLayoutParams(createUserCardLayoutParams());
        cardView.setCardBackgroundColor(getResources().getColor(R.color.light_gray));
        cardView.setRadius(16);
        cardView.setCardElevation(8);

        TextView labelTextView = createLabelTextView("User:");
        TextView textView = createMessageTextView(message);

        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.addView(labelTextView);
        linearLayout.addView(textView);

        cardView.addView(linearLayout);

        return cardView;
    }

    private CardView createChatbotCard(String message) {
        CardView cardView = new CardView(this);
        cardView.setLayoutParams(createChatbotCardLayoutParams());
        cardView.setCardBackgroundColor(getResources().getColor(R.color.lightg));
        cardView.setRadius(16);
        cardView.setCardElevation(8);

        TextView labelTextView = createLabelTextView("Bot:");
        TextView textView = createMessageTextView(message);

        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.addView(labelTextView);
        linearLayout.addView(textView);

        cardView.addView(linearLayout);

        return cardView;
    }

    private TextView createLabelTextView(String label) {
        TextView textView = new TextView(this);
        textView.setText(label);
        textView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        textView.setTextSize(18);
        textView.setPadding(16, 0, 16, 4);
        textView.setTypeface(ResourcesCompat.getFont(this, R.font.luxurious_roman));
        return textView;
    }

    private TextView createMessageTextView(String message) {
        TextView textView = new TextView(this);
        textView.setText(message);
        textView.setTextColor(getResources().getColor(android.R.color.black));
        textView.setTextSize(20);
        textView.setPadding(16, 4, 16, 16);
        textView.setTypeface(ResourcesCompat.getFont(this, R.font.luxurious_roman));
        return textView;
    }

    private LinearLayout.LayoutParams createUserCardLayoutParams() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.85),
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(30, 8, 0, 8);
        return layoutParams;
    }

    private LinearLayout.LayoutParams createChatbotCardLayoutParams() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.85),
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(0, 8, 30, 8);
        return layoutParams;
    }

    private String getResponse(String userQuery) {
        List<QAModel> qaList = qaDao.getAllQA();
        for (QAModel qaModel : qaList) {
            String question = qaModel.getQuestion().toLowerCase();
            if (userQuery.contains(question) || question.contains(userQuery)) {
                return qaModel.getAnswer();
            }
        }
        return "I'm a simple chatbot. Ask me anything!";
    }
}