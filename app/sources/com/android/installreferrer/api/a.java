package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.commons.InstallReferrerCommons;
import defpackage.k530;
import defpackage.o6g;
import defpackage.p6g;
import defpackage.q6g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ServiceConnection {
    public final InstallReferrerStateListener b;
    public final /* synthetic */ b c;

    public a(b bVar, InstallReferrerStateListener installReferrerStateListener) {
        this.c = bVar;
        if (installReferrerStateListener != null) {
            this.b = installReferrerStateListener;
        } else {
            k530.m("Please specify a listener to know when setup is done.");
            throw null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q6g q6gVar;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i = p6g.b;
        if (iBinder == null) {
            q6gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof q6g)) {
                o6g o6gVar = new o6g();
                o6gVar.b = iBinder;
                q6gVar = o6gVar;
            } else {
                q6gVar = (q6g) iInterfaceQueryLocalInterface;
            }
        }
        b bVar = this.c;
        bVar.c = q6gVar;
        bVar.a = (byte) 2;
        this.b.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        b bVar = this.c;
        bVar.c = null;
        bVar.a = (byte) 0;
        this.b.onInstallReferrerServiceDisconnected();
    }
}
