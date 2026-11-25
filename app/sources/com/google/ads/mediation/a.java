package com.google.ads.mediation;

import android.os.RemoteException;
import defpackage.bh40;
import defpackage.cn1;
import defpackage.gtk;
import defpackage.hys;
import defpackage.jyg;
import defpackage.mo40;
import defpackage.oc40;
import defpackage.oyg;
import defpackage.ryi;
import defpackage.vp40;
import defpackage.zi40;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends oyg {
    public final AbstractAdViewAdapter l;
    public final gtk m;

    public a(AbstractAdViewAdapter abstractAdViewAdapter, gtk gtkVar) {
        this.l = abstractAdViewAdapter;
        this.m = gtkVar;
    }

    @Override // defpackage.d0f
    public final void N0(ryi ryiVar) {
        ((hys) this.m).x(ryiVar);
    }

    @Override // defpackage.d0f
    public final void O0(Object obj) {
        jyg jygVar = (jyg) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.l;
        abstractAdViewAdapter.mInterstitialAd = jygVar;
        gtk gtkVar = this.m;
        vp40 vp40Var = new vp40(abstractAdViewAdapter, gtkVar);
        bh40 bh40Var = (bh40) jygVar;
        bh40Var.getClass();
        try {
            mo40 mo40Var = bh40Var.b;
            if (mo40Var != null) {
                mo40Var.q1(new oc40(vp40Var));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        hys hysVar = (hys) gtkVar;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdLoaded.");
        try {
            ((zi40) hysVar.c).B();
        } catch (RemoteException e2) {
            zvz.Y("#007 Could not call remote method.", e2);
        }
    }
}
