package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bro extends unh implements Function1 {
    public static final bro i;
    public static final bro j;
    public static final bro k;
    public static final bro l;
    public static final bro m;
    public static final bro n;
    public static final bro o;
    public static final bro p;
    public static final bro q;
    public static final bro r;
    public static final bro s;
    public static final bro t;
    public final /* synthetic */ byte h;

    static {
        int i2 = 1;
        i = new bro(i2, (byte) 0);
        j = new bro(i2, (byte) 1);
        k = new bro(i2, (byte) 2);
        l = new bro(i2, (byte) 3);
        m = new bro(i2, (byte) 4);
        n = new bro(i2, (byte) 5);
        o = new bro(i2, (byte) 6);
        p = new bro(i2, (byte) 7);
        q = new bro(i2, (byte) 8);
        r = new bro(i2, (byte) 9);
        s = new bro(i2, (byte) 10);
        t = new bro(i2, (byte) 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bro(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                bvh bvhVar = (bvh) obj;
                if (bvhVar.I()) {
                    bvhVar.G();
                }
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                Context context = (Context) obj;
                context.getClass();
                return new cuu(context);
            case 4:
                CorruptionException corruptionException = (CorruptionException) obj;
                corruptionException.getClass();
                Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + q6c.i() + CoreConstants.DOT, corruptionException);
                return new ghl(true);
            case 5:
                skr skrVar = (skr) obj;
                skrVar.getClass();
                return skrVar.a + " = " + skrVar.c;
            case 6:
                ((Throwable) obj).getClass();
                return Unit.a;
            case 7:
                obj.getClass();
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                int i2 = ((xeg) obj).a;
                return Unit.a;
            case 10:
                return Unit.a;
            default:
                int i3 = ((xeg) obj).a;
                return Unit.a;
        }
    }
}
