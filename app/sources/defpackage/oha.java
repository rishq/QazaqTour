package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.common.HttpHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0012Jf\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\u00042\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, d2 = {"Loha;", "", "", "trailId", "", HttpHeaders.DATE, "", "", "hours", "", "showMore", "overlayType", "sentenceUnits", "dataInterval", "Llbt;", "Lqgo;", DateTokenConverter.CONVERTER_KEY, "(JLjava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nha", "AllTrails:overlays-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface oha {
    @c6e("weather-service/v2/trails/{trailId}/overlay")
    Object d(@pqp("trailId") long j, @itr(HttpHeaders.DATE) String str, @itr("hours[]") List<Integer> list, @itr("showMore") boolean z, @itr("overlayType") String str2, @itr("sentenceUnits") String str3, @itr("dataInterval") Integer num, Continuation<? super lbt<qgo>> continuation);
}
