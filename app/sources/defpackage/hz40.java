package defpackage;

import com.google.android.gms.internal.ads.zzduh;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hz40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f2w c;

    public /* synthetic */ hz40(f2w f2wVar, byte b) {
        this.b = b;
        this.c = f2wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        f2w f2wVar = this.c;
        switch (b) {
            case 0:
                f2wVar.s(new zzduh(3));
                break;
            default:
                ((mj50) ((xd50) ((ftg) f2wVar.g).f).d).D0();
                break;
        }
    }
}
