package bo.p000app;

import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import defpackage.u;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bo.app.l5, reason: from Kotlin metadata */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"Landroid/content/Context;", "", "prefsFilename", "currentSdkVersion", "Landroid/content/SharedPreferences;", "a", "android-sdk-base_release"}, k = 2, mv = {1, 6, 0})
public abstract class Context {
    private static final String a = BrazeLogger.INSTANCE.getBrazeLogTag("SharedPrefUtils");

    /* JADX INFO: renamed from: bo.app.l5$a */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(0);
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder("Detected SDK update from '");
            sb.append(this.b);
            sb.append("' -> '");
            sb.append(this.c);
            sb.append("'. Clearing ");
            return u.p(sb, this.d, " storage.");
        }
    }

    public static final SharedPreferences a(android.content.Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        String string = sharedPreferences.getString("last_accessed_sdk_version", "");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!Intrinsics.f(str2, string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.V, (Throwable) null, (Function0) new a(string, str2, str), 4, (Object) null);
            editorEdit.clear().apply();
        }
        editorEdit.putString("last_accessed_sdk_version", str2).apply();
        return sharedPreferences;
    }

    public static /* synthetic */ SharedPreferences a(android.content.Context context, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "24.3.0";
        }
        return a(context, str, str2);
    }
}
