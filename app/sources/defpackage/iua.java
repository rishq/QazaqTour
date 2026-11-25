package defpackage;

import android.os.RemoteException;
import androidx.health.platform.client.error.ErrorStatus;
import java.io.IOException;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iua {
    public static final Map a;

    static {
        uos uosVar = tos.a;
        a = sjk.e(new Pair(1, uosVar.b(UnsupportedOperationException.class)), new Pair(2, uosVar.b(UnsupportedOperationException.class)), new Pair(3, uosVar.b(UnsupportedOperationException.class)), new Pair(4, uosVar.b(SecurityException.class)), new Pair(10000, uosVar.b(SecurityException.class)), new Pair(Integer.valueOf(fta.NOT_ALLOWED), uosVar.b(SecurityException.class)), new Pair(Integer.valueOf(fta.EMPTY_PERMISSION_LIST), uosVar.b(IllegalArgumentException.class)), new Pair(Integer.valueOf(fta.PERMISSION_NOT_DECLARED), uosVar.b(SecurityException.class)), new Pair(Integer.valueOf(fta.INVALID_PERMISSION_RATIONALE_DECLARATION), uosVar.b(SecurityException.class)), new Pair(Integer.valueOf(fta.INVALID_UID), uosVar.b(RemoteException.class)), new Pair(Integer.valueOf(fta.DATABASE_ERROR), uosVar.b(IOException.class)), new Pair(Integer.valueOf(fta.INTERNAL_ERROR), uosVar.b(RemoteException.class)), new Pair(Integer.valueOf(fta.CHANGES_TOKEN_OUTDATED), uosVar.b(RemoteException.class)), new Pair(Integer.valueOf(fta.TRANSACTION_TOO_LARGE), uosVar.b(RemoteException.class)));
    }

    public static final Exception a(ErrorStatus errorStatus) {
        int i = errorStatus.c;
        String str = errorStatus.d;
        ceh cehVar = (ceh) a.get(Integer.valueOf(i));
        if (cehVar == null) {
            return new UnsupportedOperationException(str);
        }
        uos uosVar = tos.a;
        if (cehVar.equals(uosVar.b(SecurityException.class))) {
            return new SecurityException(str);
        }
        if (cehVar.equals(uosVar.b(RemoteException.class))) {
            return new RemoteException(str);
        }
        if (cehVar.equals(uosVar.b(IllegalArgumentException.class))) {
            return new IllegalArgumentException(str);
        }
        return cehVar.equals(uosVar.b(IOException.class)) ? new IOException(str) : new UnsupportedOperationException(str);
    }
}
