package defpackage;

import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JB\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Llna;", "", "", "petId", "", "", "Lt6t;", "parameters", "Lyfl;", ContentType.Image.TYPE, "Llbt;", "Ln4q;", "a", "(JLjava/util/Map;Lyfl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AllTrails.feature:feature-pets-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface lna {
    @xfl
    @mro("xxxxxxxxxxxxxxxpets/{petId}")
    Object a(@pqp("petId") long j, @kpp Map<String, t6t> map, @ipp yfl yflVar, Continuation<? super lbt<n4q>> continuation);
}
