package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.os.Parcel;
import com.google.android.gms.appset.zza;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dwx implements yv6, jxa, mx9, iys {
    public static dwx b;

    public static Path c(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    @Override // defpackage.mx9
    public lx9 a(Context context, String str, kx9 kx9Var) {
        lx9 lx9Var = new lx9();
        int iB = kx9Var.b(context, str, true);
        lx9Var.b = iB;
        if (iB != 0) {
            lx9Var.c = 1;
            return lx9Var;
        }
        int iC = kx9Var.c(context, str);
        lx9Var.a = iC;
        if (iC != 0) {
            lx9Var.c = -1;
        }
        return lx9Var;
    }

    @Override // defpackage.yv6
    public tv20 b(ek20 ek20Var, int i, ReferenceQueue referenceQueue) {
        return new ck20(ek20Var, i, referenceQueue).b;
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        j560 j560Var = (j560) ((h350) mh1Var).getService();
        zza zzaVar = new zza(null, null);
        jx60 jx60Var = new jx60(heyVar);
        j560Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i = nq40.a;
        parcelObtain.writeInt(1);
        zzaVar.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(jx60Var);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            j560Var.b.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
