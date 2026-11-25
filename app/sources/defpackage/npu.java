package defpackage;

import android.os.IBinder;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class npu {
    public static final emv a;
    public static final emv b;
    public static final emv c;
    public static final emv d;
    public static final t42 e;
    public static final t42 f;
    public static final z42 g;
    public static final z42 h;
    public static final t42 i;
    public static final t42 j;
    public static final z42 k;
    public static final z42 l;
    public static final emv m;
    public static final emv n;
    public static final emv o;

    static {
        uos uosVar = tos.a;
        a = new xuq(uosVar.b(CharSequence.class)).getDescriptor();
        b = new xuq(uosVar.b(Parcelable.class)).getDescriptor();
        c = new xuq(uosVar.b(Serializable.class)).getDescriptor();
        d = new xuq(uosVar.b(IBinder.class)).getDescriptor();
        zp8 zp8Var = zp8.b;
        e = cn3.b(uosVar.b(Parcelable.class), zp8Var).c;
        f = cn3.b(uosVar.b(Parcelable.class), new xuq(uosVar.b(Parcelable.class))).c;
        g = new z42(zp8Var.getDescriptor(), (byte) 0);
        emv descriptor = new xuq(uosVar.b(Parcelable.class)).getDescriptor();
        descriptor.getClass();
        h = new z42(descriptor, (byte) 0);
        i = cn3.b(uosVar.b(CharSequence.class), si4.a).c;
        j = cn3.b(uosVar.b(CharSequence.class), new xuq(uosVar.b(CharSequence.class))).c;
        gmv gmvVar = si4.b;
        gmvVar.getClass();
        k = new z42(gmvVar, (byte) 0);
        emv descriptor2 = new xuq(uosVar.b(CharSequence.class)).getDescriptor();
        descriptor2.getClass();
        l = new z42(descriptor2, (byte) 0);
        bww bwwVar = cww.Companion;
        m = bwwVar.serializer(zp8Var).getDescriptor();
        n = bwwVar.serializer(new xuq(uosVar.b(Parcelable.class))).getDescriptor();
        o = bwwVar.serializer(cn3.V(new xuq(uosVar.b(Parcelable.class)))).getDescriptor();
    }
}
