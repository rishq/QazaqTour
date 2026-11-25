package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class al8 implements vpi, q96 {
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ al8(fz0 fz0Var, int i, long j, long j2) {
        this.d = fz0Var;
        this.c = i;
        this.b = j;
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        mox moxVar = (mox) this.d;
        u17 u17Var = (u17) obj;
        moxVar.h.getClass();
        sfg sfgVar = u17Var.a;
        long j = u17Var.c;
        oa6 oa6Var = new oa6((byte) 20);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(sfgVar.size());
        Iterator<E> it = sfgVar.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) oa6Var.apply(it.next()));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong(DateTokenConverter.CONVERTER_KEY, j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        lop lopVar = moxVar.c;
        lopVar.K(bArrMarshall.length, bArrMarshall);
        moxVar.a.g(bArrMarshall.length, lopVar);
        long j2 = u17Var.b;
        a aVar = moxVar.h;
        long j3 = this.b;
        if (j2 == -9223372036854775807L) {
            ln1.F(aVar.u == Long.MAX_VALUE);
        } else {
            long j4 = aVar.u;
            j3 = j4 == Long.MAX_VALUE ? j3 + j2 : j2 + j4;
        }
        moxVar.a.a(j3, this.c | 1, bArrMarshall.length, 0, null);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((gz0) obj).i((fz0) this.d, this.c, this.b);
    }

    public /* synthetic */ al8(mox moxVar, long j, int i) {
        this.d = moxVar;
        this.b = j;
        this.c = i;
    }
}
