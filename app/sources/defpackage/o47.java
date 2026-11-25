package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lo47;", "", "Start", "Next", "Previous", "AllTrails.infra:infra-network"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class o47 {

    @SerializedName(LinkHeader.Rel.Next)
    public static final o47 Next;

    @SerializedName("prev")
    public static final o47 Previous;

    @SerializedName("start")
    public static final o47 Start;
    public static final /* synthetic */ o47[] b;
    public static final /* synthetic */ yra c;

    static {
        o47 o47Var = new o47("Start", 0);
        Start = o47Var;
        o47 o47Var2 = new o47("Next", 1);
        Next = o47Var2;
        o47 o47Var3 = new o47("Previous", 2);
        Previous = o47Var3;
        o47[] o47VarArr = {o47Var, o47Var2, o47Var3};
        b = o47VarArr;
        c = new yra(o47VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o47 valueOf(String str) {
        return (o47) Enum.valueOf(o47.class, str);
    }

    public static o47[] values() {
        return (o47[]) b.clone();
    }
}
