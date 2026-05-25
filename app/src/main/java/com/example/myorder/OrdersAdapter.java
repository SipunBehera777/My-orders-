package com.example.myorder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.OrderViewHolder> {

    private final Context context;
    private  final List<OrderModel> orderList;
    public OrdersAdapter(Context context, List<OrderModel> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrdersAdapter.OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.item_order_card,parent,false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrdersAdapter.OrderViewHolder holder, int position) {
        OrderModel order=orderList.get(position);
        holder.tvOrderDetails.setText("05 Feb,4:46 PM | Order ID: "+order.getOrderId());
        holder.tvPickAddress.setText(order.getPickupAddresss());
        holder.tvDropAddress.setText(order.getDropAddress());
        holder.tvPrice.setText(order.getPrice());
        holder.btnStatus.setText(order.getStatus());
        holder.btnInvoice.setOnClickListener(v->{
            Toast.makeText(context, "Downloading Invoice for"+order.getOrderId(), Toast.LENGTH_SHORT).show();
        });
        holder.btnBookAgain.setOnClickListener(v->{
            Toast.makeText(context, "Rebooking Order"+order.getOrderId(), Toast.LENGTH_SHORT).show();
        });


    }


    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public class OrderViewHolder extends RecyclerView.ViewHolder {
TextView tvOrderDetails,tvPickAddress,tvDropAddress,tvPrice;
MaterialButton btnInvoice,btnBookAgain,btnStatus;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderDetails=itemView.findViewById(R.id.tvOrderDetails);
            tvPickAddress=itemView.findViewById(R.id.tvPickupAddress);
            tvDropAddress=itemView.findViewById(R.id.tvDropAddress);
            tvPrice=itemView.findViewById(R.id.tvPrice);
            btnStatus=itemView.findViewById(R.id.btnCancel);
            btnInvoice=itemView.findViewById(R.id.btnInvoice);
            btnBookAgain=itemView.findViewById(R.id.btnBookAgain);
        }
    }
}
