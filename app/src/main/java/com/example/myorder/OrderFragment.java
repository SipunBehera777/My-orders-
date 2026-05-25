package com.example.myorder;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;


public class OrderFragment extends Fragment {

    private RecyclerView rvOrders;
    private OrdersAdapter ordersAdapter;

    public OrderFragment() {
        // Required empty public constructor
    }




    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view= inflater.inflate(R.layout.fragment_order, container, false);
        initViews(view);
        setupRecyclerView();

        return view;
    }

    private void setupRecyclerView() {
        rvOrders.setLayoutManager(new LinearLayoutManager(getContext()));
        List<OrderModel> orderList=getMockOrders();
        ordersAdapter=new OrdersAdapter(getContext(),orderList);
        rvOrders.setAdapter(ordersAdapter);
    }

    private List<OrderModel> getMockOrders() {
        List<OrderModel>list=new ArrayList<>();
        list.add(new OrderModel("#ORD12345","741,Gumanwara","00, Main Rd,Shivaji Nagar,Jhansi...","₹ 229.0","CANCELED"));
        list.add(new OrderModel("#ORD12346","741,Gumanwara","00, Main Rd,Shiva Nagar,Jhansi...","₹ 229.0","CANCELED")) ;
        list.add(new OrderModel("#ORD12347","332,Gumanwara","GC72+GGV, Kamrari,Madhya Pradesh","₹ 1456.0","CANCELED"));
        return list;
    }

    private void initViews(View view) {
        rvOrders=view.findViewById(R.id.rvOrders);

    }
}