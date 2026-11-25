package defpackage;

import android.os.Bundle;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cq50 {
    public zzm a;
    public zzr b;
    public String c;
    public zzfx d;
    public boolean e;
    public ArrayList f;
    public ArrayList g;
    public zzben h;
    public zzx i;
    public AdManagerAdViewOptions j;
    public PublisherAdViewOptions k;
    public uw40 l;
    public int m = 1;
    public zzbky n;
    public final ee20 o;
    public boolean p;
    public boolean q;
    public mj50 r;
    public boolean s;
    public Bundle t;
    public vy40 u;

    public cq50() {
        ee20 ee20Var = new ee20();
        ee20Var.b = (byte) 2;
        this.o = ee20Var;
        this.p = false;
        this.q = false;
        this.s = false;
    }

    public final dq50 a() {
        cn1.y(this.c, "ad unit must not be null");
        cn1.y(this.b, "ad size must not be null");
        cn1.y(this.a, "ad request must not be null");
        return new dq50(this);
    }
}
