package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\r\u0010\u0006J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lqha;", "", "Llbt;", "", "Lpkl;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lykl;", "request", "Lbll;", "e", "(Lykl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lvkp;", "c", "", "parkId", "", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "parks-passport-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface qha {
    @lro("merit_badges/national_park_earnings/{areaId}")
    Object a(@pqp("areaId") long j, Continuation<? super lbt<Unit>> continuation);

    @c6e("merit_badges/national_parks")
    Object b(Continuation<? super lbt<List<pkl>>> continuation);

    @c6e("merit_badges/national_park_stamps")
    Object c(Continuation<? super lbt<vkp>> continuation);

    @cx7("merit_badges/national_park_earnings/{areaId}")
    Object d(@pqp("areaId") long j, Continuation<? super lbt<Unit>> continuation);

    @lro("merit_badges/national_park_visits")
    Object e(@sf3 ykl yklVar, Continuation<? super lbt<bll>> continuation);
}
