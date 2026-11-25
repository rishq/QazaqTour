package defpackage;

import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import com.google.android.material.datepicker.b;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xd8 implements Runnable {
    public final /* synthetic */ byte b;
    public final long c;
    public final Object d;

    public xd8(long j, tjn tjnVar) {
        this.b = (byte) 2;
        this.c = j;
        this.d = tjnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                b bVar = (b) obj;
                TextInputLayout textInputLayout = bVar.b;
                String str2 = bVar.e;
                Calendar calendarC = da20.c();
                Calendar calendarD = da20.d(null);
                calendarD.setTimeInMillis(j);
                if (calendarC.get(1) == calendarD.get(1)) {
                    DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd", Locale.getDefault());
                    instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                    str = instanceForSkeleton.format(new Date(j));
                } else {
                    DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMd", Locale.getDefault());
                    instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                    str = instanceForSkeleton2.format(new Date(j));
                }
                textInputLayout.setError(String.format(str2, str));
                ((sew) bVar).h.a();
                break;
            case 1:
                ((bix) obj).request(j);
                break;
            case 2:
                tjn tjnVar = (tjn) obj;
                if (tjnVar.compareAndSet(j, Long.MAX_VALUE)) {
                    jj9.dispose(tjnVar.e);
                    tjnVar.b.onError(new TimeoutException(jza.c(2L, TimeUnit.SECONDS)));
                    tjnVar.c.dispose();
                }
                break;
            case 3:
                ((r740) obj).c2(j);
                break;
            default:
                cu60 cu60Var = (cu60) obj;
                ((ln60) cu60Var.c).l().Y1(j);
                cu60Var.g = null;
                break;
        }
    }

    public /* synthetic */ xd8(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }
}
