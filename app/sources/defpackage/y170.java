package defpackage;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.internal.zzhf;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y170 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AbstractSafeParcelable c;

    public /* synthetic */ y170(xu30 xu30Var, AbstractSafeParcelable abstractSafeParcelable, byte b) {
        this.b = b;
        this.c = abstractSafeParcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        AbstractSafeParcelable abstractSafeParcelable = this.c;
        switch (b) {
            case 0:
                DataHolder dataHolder = ((zzhf) abstractSafeParcelable).c;
                int i = dataHolder.f;
                dataHolder.close();
                break;
            default:
                DataHolder dataHolder2 = (DataHolder) abstractSafeParcelable;
                int i2 = dataHolder2.f;
                dataHolder2.close();
                break;
        }
    }
}
