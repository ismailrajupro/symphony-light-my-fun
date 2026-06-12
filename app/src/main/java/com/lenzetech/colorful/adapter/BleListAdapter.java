package com.lenzetech.colorful.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.clj.fastble.data.BleDevice;
import com.lenzetech.colorful.application.MyApplication;
import com.lenzetech.colorful.entity.BleListItem;
import com.lenzetech.colorful.eventbus.EventType;
import com.lenzetech.colorful.eventbus.MessageEvent;
import com.lenzetech.colorful.room.AppDatabase;
import com.lenzetech.ledcolorful.R;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class BleListAdapter extends RecyclerView.Adapter<BleListAdapter.ItemHolder> {
    private Context mContext;
    private List<BleListItem> mItems;

    public BleListAdapter(List<BleListItem> list, Context context) {
        this.mItems = list;
        this.mContext = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ItemHolder itemHolder, final int i) {
        final BleListItem bleListItem = this.mItems.get(i);
        itemHolder.name.setText(bleListItem.getName());
        itemHolder.mac.setText(bleListItem.getMac());
        itemHolder.rssi.setText(Integer.toString(bleListItem.getRssi()));
        int bleStatus = bleListItem.getBleStatus();
        if (bleStatus == 0) {
            itemHolder.con.setText(itemHolder.con.getContext().getResources().getString(R.string.ble_connected));
            itemHolder.con.setBackgroundResource(R.drawable.style_btn_connected);
        } else if (bleStatus == 1) {
            itemHolder.con.setText(itemHolder.con.getContext().getResources().getString(R.string.ble_disconnected));
            itemHolder.con.setBackgroundResource(R.drawable.style_btn_disconnect);
        } else if (bleStatus == 2) {
            itemHolder.con.setText(itemHolder.con.getContext().getResources().getString(R.string.ble_connecting));
            itemHolder.con.setBackgroundResource(R.drawable.style_btn_connected);
        }
        itemHolder.con.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.adapter.BleListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int bleStatus2 = bleListItem.getBleStatus();
                if (bleStatus2 == 0) {
                    BleDevice bleDeviceSelectDeviceByMac = MyApplication.getInstance().selectDeviceByMac(bleListItem.getMac());
                    if (bleDeviceSelectDeviceByMac != null) {
                        MyApplication.getInstance().disReConnectBles.add(bleDeviceSelectDeviceByMac);
                    }
                    MyApplication.getInstance().disConnectBindDevice(bleListItem.getMac());
                    return;
                }
                if (bleStatus2 != 1) {
                    return;
                }
                if (MyApplication.getInstance().selectDeviceByMac(bleListItem.getMac()) != null) {
                    BleListAdapter.this.removeByIterator(MyApplication.getInstance().selectDeviceByMac(bleListItem.getMac()));
                }
                if (AppDatabase.getInstance(BleListAdapter.this.mContext).bleDao().selectBindBleMac(bleListItem.getMac()) == null) {
                    BleDevice bleDevice = MyApplication.getInstance().bleDeviceHashMap.get(bleListItem);
                    MyApplication.getInstance().connect(bleDevice);
                    BleListAdapter.this.removeByIterator(bleDevice);
                    AppDatabase.getInstance(BleListAdapter.this.mContext).bleDao().insertBindBle(bleListItem);
                    EventBus.getDefault().post(new MessageEvent(EventType.REMOVE_SCAN_BLE, new byte[]{(byte) i}));
                    return;
                }
                MyApplication.getInstance().connectBindDevice(bleListItem.getMac());
                itemHolder.con.setText(itemHolder.con.getContext().getResources().getString(R.string.ble_connecting));
                itemHolder.con.setBackgroundResource(R.drawable.style_btn_connected);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ItemHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ItemHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_ble_item, viewGroup, false));
    }

    static class ItemHolder extends RecyclerView.ViewHolder {
        Button con;
        TextView mac;
        TextView name;
        TextView rssi;

        ItemHolder(View view) {
            super(view);
            this.con = (Button) view.findViewById(R.id.con);
            this.name = (TextView) view.findViewById(R.id.name);
            this.mac = (TextView) view.findViewById(R.id.mac);
            this.rssi = (TextView) view.findViewById(R.id.rssi);
        }
    }

    public void removeByIterator(BleDevice bleDevice) {
        Iterator<BleDevice> it = MyApplication.getInstance().disReConnectBles.iterator();
        while (it.hasNext()) {
            if (it.next().getMac().equals(bleDevice.getMac())) {
                it.remove();
            }
        }
    }
}
