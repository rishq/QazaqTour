package defpackage;

import androidx.datastore.core.CorruptionException;
import ch.qos.logback.classic.Level;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ft10 {
    public static final ft10 a = new ft10();
    public static final ct10 b;

    static {
        ct10 ct10VarN = ct10.N();
        ct10VarN.getClass();
        b = ct10VarN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InputStream inputStream, yk6 yk6Var) throws CorruptionException {
        dt10 dt10Var;
        if (yk6Var instanceof dt10) {
            dt10Var = (dt10) yk6Var;
            int i = dt10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                dt10Var.j = i - Level.ALL_INT;
            } else {
                dt10Var = new dt10(this, yk6Var);
            }
        } else {
            dt10Var = new dt10(this, yk6Var);
        }
        Object objK0 = dt10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dt10Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                et10 et10Var = new et10(inputStream, null);
                dt10Var.j = 1;
                objK0 = ln1.K0(yn8Var, et10Var, dt10Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            return ct10.y0(new ByteArrayInputStream((byte[]) objK0));
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Cannot read proto.", e);
        } catch (IOException e2) {
            throw new CorruptionException("Cannot read proto.", e2);
        }
    }
}
