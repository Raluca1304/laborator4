package ro.pub.cs.systems.eim.lab4.ContactsManager

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ContactsManager : AppCompatActivity() {

    private lateinit var saveButton: Button
    private lateinit var showAdditionalFieldsButton: Button
    private lateinit var cancelButton: Button
    private lateinit var editJobTitle: EditText
    private lateinit var editCompany: EditText
    private lateinit var editWebsite: EditText
    private lateinit var editIM: EditText
    private lateinit var editName: EditText
    private lateinit var editPhone: EditText
    private lateinit var editEmail: EditText
    private lateinit var editAddress: EditText

    private lateinit var additionalFieldsLayout: LinearLayout
    private var isAdditionalFieldsVisible = false

    private val buttonClickListener = View.OnClickListener { view ->
        when (view.id) {
            R.id.buttonShowAdditionalFields -> {
                if (additionalFieldsLayout.visibility == View.GONE) {
                    additionalFieldsLayout.visibility = View.VISIBLE
                    showAdditionalFieldsButton.text = "Hide Additional Fields"
                } else {
                    additionalFieldsLayout.visibility = View.GONE
                    showAdditionalFieldsButton.text = "Show Additional Fields"
                }
            }

            R.id.buttonSave -> {

            }

            R.id.buttonCancel -> {

            }
        }
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contacts_manager)

        saveButton = findViewById(R.id.buttonSave)
        showAdditionalFieldsButton = findViewById(R.id.buttonShowAdditionalFields)
        cancelButton = findViewById(R.id.buttonCancel)
        editJobTitle = findViewById(R.id.editJobTitle)
        editCompany = findViewById(R.id.editCompany)
        editWebsite = findViewById(R.id.editWebsite)
        editIM = findViewById(R.id.editIM)
        editName = findViewById(R.id.editTextName)
        editPhone = findViewById(R.id.editTextPhone)
        editEmail = findViewById(R.id.editTextEmail)
        editAddress = findViewById(R.id.editTextAddress)
        additionalFieldsLayout = findViewById(R.id.additionalFields)

        showAdditionalFieldsButton.setOnClickListener(buttonClickListener)
        saveButton.setOnClickListener(buttonClickListener)
        cancelButton.setOnClickListener(buttonClickListener)


    }

}