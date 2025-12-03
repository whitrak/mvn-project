function checkPass() {
    if (document.getElementById('password').value ==
    document.getElementById('cpassword').value) {
    document.getElementById('warning').style.color = 'green';
    document.getElementById('warning').innerHTML = '*matching';
    document.getElementById('warning').style.fontSize = '10pt';
  } else {
    document.getElementById('warning').style.color = 'red';
    document.getElementById('warning').innerHTML = '*not matching';
    document.getElementById('warning').style.fontSize = '10pt';
  }
}

document.addEventListener("DOMContentLoaded", function() {
    // ambil elemen select secara eksplisit (tidak mengandalkan global id)
    const borrowerSelect = document.getElementById("borrowerSelect");
    const librarianSelect = document.getElementById("librarianSelect");
    const bukuSelect = document.getElementById("bukuSelect");

    // input fields (dipakai untuk clear setelah tambah)
    const inputs = {
        b_judul: document.getElementById("b_judul"),
        b_penerbit: document.getElementById("b_penerbit"),
        b_pengarang: document.getElementById("b_pengarang"),
        b_tipe: document.getElementById("b_tipe"),

        k_judul: document.getElementById("k_judul"),
        k_penerbit: document.getElementById("k_penerbit"),
        k_pengarang: document.getElementById("k_pengarang"),
        k_volume: document.getElementById("k_volume"),

        n_judul: document.getElementById("n_judul"),
        n_penerbit: document.getElementById("n_penerbit"),
        n_pengarang: document.getElementById("n_pengarang"),
        n_halaman: document.getElementById("n_halaman"),

        br_user: document.getElementById("br_user"),
        br_kode: document.getElementById("br_kode"),
        br_no: document.getElementById("br_no"),

        lb_user: document.getElementById("lb_user"),
        lb_kode: document.getElementById("lb_kode"),
        lb_hp: document.getElementById("lb_hp"),
    };

    // fungsi tambah baris (dipanggil dari onclick button)
    window.addRow = function(tableId) {
        const table = document.getElementById(tableId);
        let rowData = [];

        if (tableId === 'bukuTable') {
            rowData = [inputs.b_judul.value, inputs.b_penerbit.value, inputs.b_pengarang.value, inputs.b_tipe.value];
        }
        if (tableId === 'komikTable') {
            rowData = [inputs.k_judul.value, inputs.k_penerbit.value, inputs.k_pengarang.value, inputs.k_volume.value];
        }
        if (tableId === 'novelTable') {
            rowData = [inputs.n_judul.value, inputs.n_penerbit.value, inputs.n_pengarang.value, inputs.n_halaman.value];
        }
        if (tableId === 'borrowerTable') {
            rowData = [inputs.br_user.value, inputs.br_kode.value, inputs.br_no.value];
        }
        if (tableId === 'librarianTable') {
            rowData = [inputs.lb_user.value, inputs.lb_kode.value, inputs.lb_hp.value];
        }

        // cek jika semua kosong, jangan tambahkan
        const allEmpty = rowData.every(v => (!v || v.trim() === ""));
        if (allEmpty) return;

        const tr = document.createElement('tr');
        rowData.forEach(val => {
            const td = document.createElement('td');
            td.textContent = val;
            td.contentEditable = true;
            tr.appendChild(td);
        });

        const aksi = document.createElement('td');
        // tombol hapus juga memanggil update dropdown setelah remove
        aksi.innerHTML = `<button onclick="this.parentElement.parentElement.remove(); updateDropdowns();">Hapus</button>`;
        tr.appendChild(aksi);

        table.appendChild(tr);

        // clear input fields yang relevan
        if (tableId === 'bukuTable') {
            inputs.b_judul.value = ""; inputs.b_penerbit.value = ""; inputs.b_pengarang.value = ""; inputs.b_tipe.value = "";
        }
        if (tableId === 'komikTable') {
            inputs.k_judul.value = ""; inputs.k_penerbit.value = ""; inputs.k_pengarang.value = ""; inputs.k_volume.value = "";
        }
        if (tableId === 'novelTable') {
            inputs.n_judul.value = ""; inputs.n_penerbit.value = ""; inputs.n_pengarang.value = ""; inputs.n_halaman.value = "";
        }
        if (tableId === 'borrowerTable') {
            inputs.br_user.value = ""; inputs.br_kode.value = ""; inputs.br_no.value = "";
        }
        if (tableId === 'librarianTable') {
            inputs.lb_user.value = ""; inputs.lb_kode.value = ""; inputs.lb_hp.value = "";
        }

        updateDropdowns();
    };

    // update dropdown dari isi tabel (mengabaikan header)
    window.updateDropdowns = function() {
        const borrowerTds = [...document.querySelectorAll('#borrowerTable tr:not(:first-child) td:first-child')].map(td => td.textContent).filter(t => t && t.trim() !== "");
        const librarianTds = [...document.querySelectorAll('#librarianTable tr:not(:first-child) td:first-child')].map(td => td.textContent).filter(t => t && t.trim() !== "");
        const bukuTds = [...document.querySelectorAll('#bukuTable tr:not(:first-child) td:first-child')].map(td => td.textContent).filter(t => t && t.trim() !== "");

        if (borrowerTds.length) {
            borrowerSelect.innerHTML = borrowerTds.map(v => `<option>${v}</option>`).join('');
        } else {
            borrowerSelect.innerHTML = `<option value="" disabled selected>-- tidak ada borrower --</option>`;
        }

        if (librarianTds.length) {
            librarianSelect.innerHTML = librarianTds.map(v => `<option>${v}</option>`).join('');
        } else {
            librarianSelect.innerHTML = `<option value="" disabled selected>-- tidak ada librarian --</option>`;
        }

        if (bukuTds.length) {
            bukuSelect.innerHTML = bukuTds.map(v => `<option>${v}</option>`).join('');
        } else {
            bukuSelect.innerHTML = `<option value="" disabled selected>-- tidak ada buku --</option>`;
        }
    };
    
    function enableEdit(button) {
    let row = button.parentElement.parentElement;
    let cells = row.querySelectorAll("td[contenteditable]");

    // aktifkan edit
    cells.forEach(td => td.contentEditable = true);

    // ganti tombol Edit → Save
    button.textContent = "Save";
    button.onclick = function() { saveEdit(this); };
}

function saveEdit(button) {
    let row = button.parentElement.parentElement;
    let cells = row.querySelectorAll("td[contenteditable]");

    // matikan edit
    cells.forEach(td => td.contentEditable = false);

    // ganti Save → Edit
    button.textContent = "Edit";
    button.onclick = function() { enableEdit(this); };
}

// dipakai setiap kali baris baru dibuat
function addRow(tableId) {
    let table = document.getElementById(tableId);
    let inputs = table.previousElementSibling.querySelectorAll("input");

    let newRow = table.insertRow(-1);

    // isi berdasarkan input
    inputs.forEach(input => {
        let cell = newRow.insertCell();
        cell.textContent = input.value;
        cell.contentEditable = true;
        input.value = "";
    });

    // tambah kolom aksi
    let actionCell = newRow.insertCell();
    actionCell.innerHTML = `
        <button onclick="enableEdit(this)">Edit</button>
        <button onclick="this.parentElement.parentElement.remove()">Hapus</button>
    `;
}


    // jalankan sekali di awal (misal ada data preloaded)
    updateDropdowns();


    // ====== FORM PEMINJAMAN ======
    let pinjamID = 1;
    const peminjamanForm = document.querySelector("#peminjaman form");
    peminjamanForm.addEventListener("submit", function(e) {
        e.preventDefault();

        const borrower = borrowerSelect.value;
        const librarian = librarianSelect.value;
        const buku = bukuSelect.value;
        const jumlahInput = this.querySelector("input[type='number']");
        const tanggalInput = this.querySelector("input[type='date']");

        // validasi sederhana
        if (!borrower) { alert("Pilih borrower dulu."); return; }
        if (!librarian) { alert("Pilih librarian dulu."); return; }
        if (!buku) { alert("Pilih buku dulu."); return; }
        if (!jumlahInput.value || Number(jumlahInput.value) <= 0) { alert("Jumlah harus > 0"); jumlahInput.focus(); return; }
        if (!tanggalInput.value) { alert("Pilih tanggal peminjaman"); tanggalInput.focus(); return; }

        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${pinjamID++}</td>
            <td>${borrower}</td>
            <td>${librarian}</td>
            <td>${buku}</td>
            <td>${jumlahInput.value}</td>
            <td>${tanggalInput.value}</td>
        `;

        document.getElementById("riwayatTable").appendChild(tr);

        // reset form
        this.reset();
    });

    // expose updateDropdowns ke global (sudah dilakukan) dan juga pastikan dipanggil
    window.updateDropdowns = window.updateDropdowns;

    function showSuccessAlert() {
    alert("Peminjaman berhasil!");
    return true; // lanjut submit form ke server
}
});