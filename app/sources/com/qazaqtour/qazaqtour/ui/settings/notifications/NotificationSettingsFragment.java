package com.qazaqtour.qazaqtour.ui.settings.notifications;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import defpackage.a3k;
import defpackage.dcn;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fv5;
import defpackage.g7;
import defpackage.hrm;
import defpackage.ibn;
import defpackage.ijm;
import defpackage.isg;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.mth;
import defpackage.myh;
import defpackage.pxd;
import defpackage.tck;
import defpackage.tos;
import defpackage.u;
import defpackage.unf;
import defpackage.v81;
import defpackage.vbh;
import defpackage.vwh;
import defpackage.w7f;
import defpackage.wdj;
import defpackage.wsr;
import defpackage.xb;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z68;
import defpackage.zn2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/settings/notifications/NotificationSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "fv5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NotificationSettingsFragment extends Fragment {
    public el20 b;
    public final g7 c;
    public final zn2 d;
    public final zn2 e;
    public final zn2 f;
    public static final /* synthetic */ dgh[] h = {new khl(NotificationSettingsFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentNotificationSettingsBinding;", 0), new khl(NotificationSettingsFragment.class, "adapter", "getAdapter()Lcom/qazaqtour/infra/legacy/groupie/GroupAdapter;", 0), new khl(NotificationSettingsFragment.class, "notificationSettingsGroupFactory", "getNotificationSettingsGroupFactory()Lcom/qazaqtour/qazaqtour/ui/settings/notifications/groupie/NotificationSettingsGroupFactory;", 0)};
    public static final fv5 g = new fv5();

    public NotificationSettingsFragment() {
        tck tckVar = new tck(this, (byte) 25);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 14), (byte) 15));
        this.c = new g7(tos.a.b(dcn.class), new a3k(xvhVarA, (byte) 2), tckVar, new a3k(xvhVarA, (byte) 3));
        this.d = e78.h(this);
        this.e = e78.h(this);
        this.f = e78.h(this);
    }

    public final dcn T() {
        return (dcn) this.c.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = pxd.t;
        pxd pxdVar = (pxd) z68.c(layoutInflater, R.layout.fragment_notification_settings, viewGroup, false);
        pxdVar.getClass();
        dgh[] dghVarArr = h;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.d;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = pxdVar;
        View view = ((pxd) zn2Var.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        super.onResume();
        dcn dcnVarT = T();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        vwh vwhVar = dcnVarT.f;
        boolean zAreNotificationsEnabled = ((NotificationManagerCompat) vwhVar.c).areNotificationsEnabled();
        List<NotificationChannel> notificationChannels = ((NotificationManagerCompat) vwhVar.c).getNotificationChannels();
        notificationChannels.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = notificationChannels.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            NotificationChannel notificationChannel = (NotificationChannel) next;
            for (wsr wsrVar : wsr.values()) {
                if (Intrinsics.f(notificationChannel.getName(), wsrVar.getDisplayName(contextRequireContext))) {
                    arrayList.add(next);
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((NotificationChannel) it2.next()).getImportance() != 0) {
                }
            }
            z = true;
        }
        dcnVarT.d.I4(new v81(dcnVarT, zAreNotificationsEnabled, z, (byte) 3));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        xb supportActionBar;
        view.getClass();
        super.onViewCreated(view, bundle);
        q activity = getActivity();
        Continuation continuation = null;
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null && (supportActionBar = mk1Var.getSupportActionBar()) != null) {
            supportActionBar.z(requireContext().getString(R.string.push_notifications_title));
        }
        w7f w7fVar = new w7f();
        dgh[] dghVarArr = h;
        dgh dghVar = dghVarArr[1];
        zn2 zn2Var = this.e;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = w7fVar;
        ((pxd) this.d.getValue(this, dghVarArr[0])).s.setAdapter((w7f) zn2Var.getValue(this, dghVarArr[1]));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Class<dcn> cls = dcn.class;
        int i = 0;
        ibn ibnVar = new ibn(contextRequireContext, viewLifecycleOwner, new hrm(0, T(), cls, "onOpenSettingsClicked", "onOpenSettingsClicked()V", 0, (byte) 3), new mth(2, T(), cls, "onMobileNotificationSubscriptionClicked", "onMobileNotificationSubscriptionClicked(Lcom/qazaqtour/notificationsettings/domain/NotificationSubscriptionType;Z)V", i, (byte) 7), new ijm(1, T(), cls, "onPermitAvailabilityClicked", "onPermitAvailabilityClicked(Z)V", i, (byte) 19));
        dgh dghVar2 = dghVarArr[2];
        zn2 zn2Var2 = this.f;
        zn2Var2.getClass();
        dghVar2.getClass();
        zn2Var2.d = ibnVar;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new unf(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7i.STARTED, (ycd) T().d.d, (Continuation) null, (Object) this, (byte) 21), 3);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new wdj((Object) this, continuation, (byte) 24), 3);
    }
}
