package defpackage;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.coroutines.Continuation;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fzr {
    public final zt9 a;
    public final pcz b;
    public final to6 c;
    public final io6 d;
    public final io6 e;
    public final Context f;
    public final ofy g;
    public final e6x h;
    public final g1s i;

    public fzr(zt9 zt9Var, pcz pczVar, to6 to6Var, io6 io6Var, io6 io6Var2, io6 io6Var3, Context context, ofy ofyVar) {
        to6Var.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        io6Var3.getClass();
        ofyVar.getClass();
        this.a = zt9Var;
        this.b = pczVar;
        this.c = to6Var;
        this.d = io6Var2;
        this.e = io6Var3;
        this.f = context;
        this.g = ofyVar;
        e6x e6xVarO = al6.O(new zyr(b(), 1));
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        ln1.f0(to6Var, io6Var, null, new bio((Object) this, (Continuation) null, (byte) 18), 2);
    }

    public static void c(BufferedWriter bufferedWriter, ArrayList arrayList) throws IOException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        bufferedWriter.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<gpx version=\"1.1\" creator=\"MostPaths\" xmlns=\"http://www.topografix.com/GPX/1/1\">\n  <trk><name>Debug GPS Recording</name>\n");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<Location> list = (List) it.next();
            bufferedWriter.append("    <trkseg>").append('\n');
            for (Location location : list) {
                StringBuilder sb = new StringBuilder(d6e.f(location.getLongitude(), "\">", rr4.t("      <trkpt lat=\"", location.getLatitude(), "\" lon=\"")));
                sb.append('\n');
                sb.append("        <ele>" + location.getAltitude() + "</ele>");
                sb.append('\n');
                sb.append("        <time>" + simpleDateFormat.format(new Date(location.getTime())) + "</time>");
                sb.append('\n');
                sb.append("        <extensions><speed>" + location.getSpeed() + "</speed><accuracy>" + location.getAccuracy() + "</accuracy></extensions>");
                sb.append("\n      </trkpt>\n");
                bufferedWriter.append((CharSequence) sb.toString());
            }
            bufferedWriter.append("    </trkseg>").append('\n');
        }
        bufferedWriter.append("  </trk>\n</gpx>\n");
    }

    public final String a() {
        String str;
        yyr yyrVar = ((zyr) this.h.getValue()).b;
        if (yyrVar != null) {
            str = DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(yyrVar.b);
            str.getClass();
        } else {
            str = "";
        }
        return c.q("debug_gps_recording.gpx", ".gpx", d6e.B("_", str, ".gpx"), false);
    }

    public final yyr b() {
        Context context = this.f;
        try {
            File file = new File(context.getFilesDir(), "gpx_exports/debug_gps_recording.gpx");
            if (!file.exists()) {
                file = null;
            }
            if (file == null) {
                return null;
            }
            Uri uriC = FileProvider.c(context, context.getPackageName() + ".provider", file);
            uriC.getClass();
            ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(file.lastModified()).atZone(ZoneId.systemDefault());
            zonedDateTimeAtZone.getClass();
            return new yyr(uriC, zonedDateTimeAtZone);
        } catch (Exception e) {
            tfj.k(this.g.a(), "RawGpsFileRecorder", "Error verifying last recording", e, null, null, 24);
            return null;
        }
    }
}
