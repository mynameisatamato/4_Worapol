package com.worapol.pscmenu.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.worapol.pscmenu.R

class ProductDetailFragment : Fragment() {

    private lateinit var productImage: ImageView
    private lateinit var backButton: ImageButton
    private lateinit var drinkNameTh: TextView
    private lateinit var drinkNameEn: TextView
    private lateinit var drinkDescription: TextView

    private lateinit var radioSmall: RadioButton
    private lateinit var radioMedium: RadioButton
    private lateinit var radioLarge: RadioButton
    private lateinit var priceSmall: TextView
    private lateinit var priceMedium: TextView
    private lateinit var priceLarge: TextView

    private lateinit var radioBubble: RadioButton
    private lateinit var radioJelly: RadioButton

    private lateinit var notesEditText: EditText
    private lateinit var orderButton: Button

    private var productId: String? = null
    private var productName: String? = null
    private var productPrice: Double = 0.0
    private var productImageRes: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            productId = it.getString("product_id")
            productName = it.getString("product_name")
            productPrice = it.getDouble("product_price")
            productImageRes = it.getInt("product_image")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_product_detail, container, false)

        initViews(view)
        setupData()
        setupListeners()

        return view
    }

    private fun initViews(view: View) {
        productImage = view.findViewById(R.id.product_image)
        backButton = view.findViewById(R.id.back_button)
        drinkNameTh = view.findViewById(R.id.drink_name_th)
        drinkNameEn = view.findViewById(R.id.drink_name_en)
        drinkDescription = view.findViewById(R.id.drink_description)

        radioSmall = view.findViewById(R.id.radio_small)
        radioMedium = view.findViewById(R.id.radio_medium)
        radioLarge = view.findViewById(R.id.radio_large)
        priceSmall = view.findViewById(R.id.price_small)
        priceMedium = view.findViewById(R.id.price_medium)
        priceLarge = view.findViewById(R.id.price_large)

        radioBubble = view.findViewById(R.id.radio_bubble)
        radioJelly = view.findViewById(R.id.radio_jelly)

        notesEditText = view.findViewById(R.id.notes_edittext)
        orderButton = view.findViewById(R.id.order_button)
    }

    private fun setupData() {
        // ตั้งค่ารูปภาพและชื่อสินค้า
        productImage.setImageResource(productImageRes)
        drinkNameTh.text = productName
        drinkNameEn.text = productName // หรือส่งชื่อภาษาอังกฤษมาด้วย

        // ตั้งค่าราคาตามขนาด
        val basePrice = productPrice
        priceSmall.text = "฿${(basePrice * 0.5).toInt()}"
        priceMedium.text = "฿${basePrice.toInt()}"
        priceLarge.text = "฿${(basePrice * 1.75).toInt()}"

        // เลือกขนาดกลางเป็นค่าเริ่มต้น
        radioMedium.isChecked = true
    }

    private fun setupListeners() {
        backButton.setOnClickListener {
            // กลับไปหน้าก่อนหน้า
            requireActivity().supportFragmentManager.popBackStack()
        }

        orderButton.setOnClickListener {
            placeOrder()
        }
    }

    private fun placeOrder() {
        // ดึงข้อมูลที่เลือก
        val selectedSize = when {
            radioSmall.isChecked -> "แก้วเล็ก"
            radioMedium.isChecked -> "แก้วกลาง"
            radioLarge.isChecked -> "แก้วใหญ่"
            else -> "แก้วกลาง"
        }

        val selectedPrice = when {
            radioSmall.isChecked -> (productPrice * 0.5).toInt()
            radioMedium.isChecked -> productPrice.toInt()
            radioLarge.isChecked -> (productPrice * 1.75).toInt()
            else -> productPrice.toInt()
        }

        val selectedTopping = when {
            radioBubble.isChecked -> "ไข่มุก"
            radioJelly.isChecked -> "เยลลี่"
            else -> "ไม่มี"
        }

        val notes = notesEditText.text.toString()

        // แสดงข้อมูลคำสั่งซื้อ
        val orderSummary = """
            สั่งซื้อ: $productName
            ขนาด: $selectedSize
            ท็อปปิ้ง: $selectedTopping
            ราคา: ฿$selectedPrice
            หมายเหตุ: ${if (notes.isEmpty()) "ไม่มี" else notes}
        """.trimIndent()

        Toast.makeText(requireContext(), orderSummary, Toast.LENGTH_LONG).show()

        // TODO: ส่งข้อมูลไปยังหน้าตะกร้าหรือประมวลผลคำสั่งซื้อ

        // กลับไปหน้าหลัก
        requireActivity().supportFragmentManager.popBackStack()
    }

    companion object {
        fun newInstance(
            productId: String,
            productName: String,
            productPrice: Double,
            productImageRes: Int
        ) = ProductDetailFragment().apply {
            arguments = Bundle().apply {
                putString("product_id", productId)
                putString("product_name", productName)
                putDouble("product_price", productPrice)
                putInt("product_image", productImageRes)
            }
        }
    }
}