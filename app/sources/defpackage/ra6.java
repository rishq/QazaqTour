package defpackage;

import com.braze.ui.contentcards.adapters.ContentCardAdapter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ra6 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ra6(int i, int i2, ContentCardAdapter contentCardAdapter) {
        this.c = i;
        this.d = i2;
        this.e = contentCardAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                ContentCardAdapter.m68markOnScreenCardsAsRead$lambda1(i2, i, (ContentCardAdapter) obj);
                break;
            default:
                otx otxVar = (otx) obj;
                boolean z2 = true;
                if (otxVar.i != i2) {
                    otxVar.i = i2;
                    z = true;
                } else {
                    z = false;
                }
                if (otxVar.h != i) {
                    otxVar.h = i;
                } else {
                    z2 = z;
                }
                if (z2) {
                    otxVar.e();
                }
                break;
        }
    }

    public /* synthetic */ ra6(otx otxVar, int i, int i2) {
        this.e = otxVar;
        this.c = i;
        this.d = i2;
    }
}
