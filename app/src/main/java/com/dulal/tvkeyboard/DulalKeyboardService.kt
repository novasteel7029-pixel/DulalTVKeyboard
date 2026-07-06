package com.dulal.tvkeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.GridLayout

class DulalKeyboardService : InputMethodService() {

    private lateinit var keyboardGrid: GridLayout
    private var isEnglish = true

    // অতি সাধারণ এবং লাইটওয়েট লেআউটের জন্য ক্যারেক্টার সেট
    private val englishKeys = arrayOf("q", "w", "e", "r", "t", "y", "u", "i", "o", "p", 
                                      "a", "s", "d", "f", "g", "h", "j", "k", "l", 
                                      "z", "x", "c", "v", "b", "n", "m")
    
    // প্রাথমিক বাংলা ক্যারেক্টার (আপনার প্রয়োজন অনুযায়ী এখানে আরও অক্ষর বা যুক্তাক্ষর যোগ করতে পারবেন)
    private val banglaKeys = arrayOf("অ", "আ", "ই", "ঈ", "উ", "ঊ", "এ", "ঐ", "ও", "ঔ", 
                                     "ক", "খ", "গ", "ঘ", "ঙ", "চ", "ছ", "জ", "ঝ", "ঞ", 
                                     "ট", "ঠ", "ড", "ঢ", "ণ", "ত", "থ", "দ", "ধ", "ন", 
                                     "প", "ফ", "ব", "ভ", "ম", "য", "র", "ল", "শ", "ষ", 
                                     "স", "হ", "া", "ি", "ী", "ু", "ূ", "ে", "ো", "্")

    override fun onCreateInputView(): View {
        // আপনার তৈরি করা ৩ নম্বর ফাইলটি (keyboard_layout.xml) এখানে লোড হচ্ছে
        val view = layoutInflater.inflate(R.layout.keyboard_layout, null)
        keyboardGrid = view.findViewById(R.id.keyboard_grid)

        val btnSwitchLang = view.findViewById<Button>(R.id.btn_switch_lang)
        val btnSpace = view.findViewById<Button>(R.id.btn_space)
        val btnDelete = view.findViewById<Button>(R.id.btn_delete)

        // ল্যাঙ্গুয়েজ পরিবর্তন বাটন
        btnSwitchLang.setOnClickListener {
            isEnglish = !isEnglish
            populateKeyboard()
        }

        // স্পেস বাটন
        btnSpace.setOnClickListener {
            currentInputConnection?.commitText(" ", 1)
        }

        // ডিলিট বাটন (ব্যাকস্পেস)
        btnDelete.setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        populateKeyboard() // সার্ভিস চালুর সাথে সাথেই কিবোর্ড লোড করবে
        return view
    }

    // এই ফাংশনটি স্বয়ংক্রিয়ভাবে গ্রিডের ভেতর বাটনগুলো সাজিয়ে দেবে
    private fun populateKeyboard() {
        keyboardGrid.removeAllViews()
        val keys = if (isEnglish) englishKeys else banglaKeys

        for (key in keys) {
            val button = Button(this).apply {
                text = key
                isAllCaps = false
                isFocusable = true // রিমোটের কার্সার কাজ করার জন্য অত্যন্ত জরুরি
                isClickable = true
                
                // আপনার মূল সমস্যার সমাধান: কোনো সাজেশন ছাড়াই সরাসরি ইনপুট বক্সে লেখা পাঠানো
                setOnClickListener {
                    currentInputConnection?.commitText(key, 1)
                }
            }
            keyboardGrid.addView(button)
        }
    }
}