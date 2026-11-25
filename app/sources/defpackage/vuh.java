package defpackage;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vuh extends unh implements Function0 {
    public static final vuh i;
    public static final vuh j;
    public static final vuh k;
    public static final vuh l;
    public static final vuh m;
    public static final vuh n;
    public static final vuh o;
    public final /* synthetic */ byte h;

    static {
        int i2 = 0;
        i = new vuh(i2, (byte) 0);
        j = new vuh(i2, (byte) 1);
        k = new vuh(i2, (byte) 2);
        l = new vuh(i2, (byte) 3);
        m = new vuh(i2, (byte) 4);
        n = new vuh(i2, (byte) 5);
        o = new vuh(i2, (byte) 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vuh(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return new bvh(3);
            case 1:
                return psg.p();
            case 2:
                return null;
            case 3:
                return x7w.a;
            case 4:
                return new HashMap();
            case 5:
                return Unit.a;
            default:
                return Unit.a;
        }
    }
}
