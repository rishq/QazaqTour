package com.qazaqtour.qazaqtour.ui.list.createactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import defpackage.awd;
import defpackage.ck0;
import defpackage.dy9;
import defpackage.ek20;
import defpackage.fu6;
import defpackage.fv5;
import defpackage.k530;
import defpackage.lj20;
import defpackage.oa6;
import defpackage.tj20;
import defpackage.tt6;
import defpackage.z13;
import defpackage.z68;
import java.io.Serializable;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class CreateListActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = awd.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        awd awdVar = (awd) ek20.i(layoutInflater, R.layout.fragment_container, null, false, null);
        awdVar.getClass();
        dy9.b(this, null, 3);
        View view = awdVar.d;
        setContentView(view);
        oa6 oa6Var = new oa6((byte) 15);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(view, oa6Var);
        if (getSupportFragmentManager().F("CreateListFragment") == null) {
            long longExtra = getIntent().getLongExtra("existing list remote id key", 0L);
            long longExtra2 = getIntent().getLongExtra("existing list local id key", 0L);
            Serializable serializableExtra = getIntent().getSerializableExtra("create list mode");
            tt6 tt6Var = serializableExtra instanceof tt6 ? (tt6) serializableExtra : null;
            Intent intent = getIntent();
            intent.getClass();
            fu6 fu6Var = fu6.values()[intent.getIntExtra("CreateListActivity.Keys.StartFocus", fu6.values()[0].ordinal())];
            if (fu6Var == null) {
                fu6Var = null;
            }
            if (fu6Var == null) {
                fu6Var = fu6.None;
            }
            Serializable serializableExtra2 = getIntent().getSerializableExtra("creation screen");
            ck0 ck0Var = serializableExtra2 instanceof ck0 ? (ck0) serializableExtra2 : null;
            if (ck0Var == null) {
                k530.f("CREATION_SCREEN was not provided");
                return;
            }
            ListLeaveArguments listLeaveArguments = (ListLeaveArguments) getIntent().getParcelableExtra("CreateListActivity.Keys.ListLeaveArguments");
            if (listLeaveArguments == null) {
                k530.f("leave arguments were not provided");
                return;
            }
            fv5 fv5Var = CreateListFragment.k;
            ListId listId = new ListId(longExtra, longExtra2);
            fv5Var.getClass();
            CreateListFragment createListFragmentI = fv5.i(listId, tt6Var, fu6Var, ck0Var, listLeaveArguments);
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.n(R.id.full_screen_layout, createListFragmentI, "CreateListFragment");
            aVar.g();
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
