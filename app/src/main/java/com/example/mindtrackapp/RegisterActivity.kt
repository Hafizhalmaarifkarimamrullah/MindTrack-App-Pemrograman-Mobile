package com.example.mindtrackapp

import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. HUBUNGKAN KOTLIN DENGAN XML (Input & Layout Error-nya)
        val layoutNama = findViewById<TextInputLayout>(R.id.layoutNama)
        val inputNama = findViewById<TextInputEditText>(R.id.inputNama)

        val layoutEmail = findViewById<TextInputLayout>(R.id.layoutEmail)
        val inputEmail = findViewById<TextInputEditText>(R.id.inputEmail)

        val layoutPassword = findViewById<TextInputLayout>(R.id.layoutPassword)
        val inputPassword = findViewById<TextInputEditText>(R.id.inputPassword)

        val layoutConfirmPassword = findViewById<TextInputLayout>(R.id.layoutConfirmPassword)
        val inputConfirmPassword = findViewById<TextInputEditText>(R.id.inputConfirmPassword)

        val rgGender = findViewById<RadioGroup>(R.id.radioGroupGender)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val cbMusik = findViewById<CheckBox>(R.id.cbMusik)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val spinnerProfesi = findViewById<Spinner>(R.id.spinnerProfesi)
        val btnSubmit = findViewById<MaterialButton>(R.id.btnSubmit)

        // 2. MENGISI DATA SPINNER
        val profesiList = arrayOf("Pilih Status Pekerjaan", "Mahasiswa", "Karyawan Swasta", "Wirausaha", "PNS", "Freelancer")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, profesiList)
        spinnerProfesi.adapter = adapter

        // ==========================================
        // 3. FITUR REAL-TIME VALIDATION (POIN 02)
        // ==========================================

        // Sensor Ketik Email
        inputEmail.addTextChangedListener { teks ->
            val email = teks.toString().trim()
            if (email.isEmpty()) {
                layoutEmail.error = "Email tidak boleh kosong"
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                layoutEmail.error = "Format email tidak valid (contoh: a@b.com)"
            } else {
                layoutEmail.error = null // Menghilangkan tulisan error kalau sudah benar
            }
        }

        // Sensor Ketik Password
        inputPassword.addTextChangedListener { teks ->
            val password = teks.toString().trim()
            if (password.length < 6) {
                layoutPassword.error = "Password minimal 6 karakter"
            } else {
                layoutPassword.error = null
            }
        }

        // Sensor Ketik Confirm Password (Real-Time Match)
        inputConfirmPassword.addTextChangedListener { teks ->
            val confirm = teks.toString().trim()
            val passAsli = inputPassword.text.toString().trim()

            if (confirm != passAsli) {
                layoutConfirmPassword.error = "Password tidak cocok"
            } else {
                layoutConfirmPassword.error = null
            }
        }

        // ==========================================
        // 4. LOGIKA SAAT TOMBOL DAFTAR DIKLIK (Pengecekan Akhir & Pop-Up)
        // ==========================================
        btnSubmit.setOnClickListener {
            val nama = inputNama.text.toString().trim()

            // Cek Nama Kosong
            if (nama.isEmpty()) {
                layoutNama.error = "Nama lengkap harus diisi"
                inputNama.requestFocus()
                return@setOnClickListener
            } else {
                layoutNama.error = null
            }

            // Pastikan tidak ada error merah di form yang tertinggal
            if (layoutEmail.error != null || layoutPassword.error != null || layoutConfirmPassword.error != null ||
                inputEmail.text.toString().isEmpty() || inputPassword.text.toString().isEmpty() || inputConfirmPassword.text.toString().isEmpty()
            ) {
                Toast.makeText(this, "Mohon perbaiki isian form yang masih merah", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cek Jenis Kelamin
            if (rgGender.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Silakan pilih Jenis Kelamin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cek Hobi (Minimal 3)
            var jumlahHobi = 0
            if (cbMembaca.isChecked) jumlahHobi++
            if (cbOlahraga.isChecked) jumlahHobi++
            if (cbMusik.isChecked) jumlahHobi++
            if (cbCoding.isChecked) jumlahHobi++

            if (jumlahHobi < 0) {
                Toast.makeText(this, "Silakan pilih minimal 3 hobi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cek Spinner Profesi
            if (spinnerProfesi.selectedItemPosition == 0) {
                Toast.makeText(this, "Silakan pilih Status Pekerjaan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Lolos Validasi -> Munculkan Pop-Up Konfirmasi
            AlertDialog.Builder(this)
                .setTitle("Konfirmasi Pendaftaran")
                .setMessage("Apakah Anda yakin data yang dimasukkan sudah benar?")
                .setPositiveButton("Ya, Daftar") { dialog, _ ->
                    Toast.makeText(this, "Pendaftaran Berhasil, Halo $nama!", Toast.LENGTH_LONG).show()
                    dialog.dismiss()
                    finish() // Tutup halaman
                }
                .setNegativeButton("Batal") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        // ==========================================
        // 5. FITUR TAHAN TOMBOL (LONG PRESS) - POIN 05
        // ==========================================
        btnSubmit.setOnLongClickListener {
            // Mengosongkan semua isi form
            inputNama.text?.clear()
            inputEmail.text?.clear()
            inputPassword.text?.clear()
            inputConfirmPassword.text?.clear()

            layoutNama.error = null
            layoutEmail.error = null
            layoutPassword.error = null
            layoutConfirmPassword.error = null

            rgGender.clearCheck()
            cbMembaca.isChecked = false
            cbOlahraga.isChecked = false
            cbMusik.isChecked = false
            cbCoding.isChecked = false
            spinnerProfesi.setSelection(0)

            Toast.makeText(this, "Form berhasil di-reset ulang!", Toast.LENGTH_SHORT).show()
            true
        }
    }
}