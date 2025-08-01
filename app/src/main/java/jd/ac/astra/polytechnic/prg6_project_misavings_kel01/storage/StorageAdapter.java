package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.storage;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.FinancialStorage;

public class StorageAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<FinancialStorage> storageArrayList;
    private DbHelper dbHelper;

    public StorageAdapter(Context context, ArrayList<FinancialStorage> storageArrayList, DbHelper dbHelper) {
        this.context = context;
        this.storageArrayList = storageArrayList;
        this.dbHelper = dbHelper;
    }

    @Override
    public int getCount() {
        return storageArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return storageArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_storage, parent, false);
        }

        FinancialStorage storage = storageArrayList.get(position);

        TextView storageName = convertView.findViewById(R.id.listnamastorage);
        TextView storageStatus = convertView.findViewById(R.id.liststatusstorage);
        ImageButton updateButton = convertView.findViewById(R.id.updateButton);
        //ImageButton deleteButton = convertView.findViewById(R.id.deleteButton);

        storageName.setText(storage.getStorageName());

        // Set status text based on status value
        int status = storage.getStatus();
        if (status == 1) {
            storageStatus.setText("Aktif");
        } else {
            storageStatus.setText("Non-Aktif");
        }

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, UpdateStorage.class);
                intent.putExtra("storage_id", storage.getStorageId());
                intent.putExtra("storage_name", storage.getStorageName());
                context.startActivity(intent);
            }
        });

//        deleteButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder = new AlertDialog.Builder(context);
//                builder.setTitle("Konfirmasi Hapus");
//                builder.setMessage("Apakah Anda yakin ingin menghapus storage ini?");
//                builder.setPositiveButton("Ya", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        dbHelper.deleteFinancialStorage(storage.getStorageId());
//                        storageArrayList.remove(position);
//                        notifyDataSetChanged();
//
//                        Toast.makeText(context, "Storage berhasil dihapus", Toast.LENGTH_SHORT).show();
//                    }
//                });
//                builder.setNegativeButton("Tidak", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        // Tidak melakukan apa-apa, dismiss dialog
//                    }
//                });
//                AlertDialog dialog = builder.create();
//                dialog.show();
//            }
//        });

        return convertView;
    }



}
