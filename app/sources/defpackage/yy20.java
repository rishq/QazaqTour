package defpackage;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yy20 {
    public final zgx a;

    public yy20(zgx zgxVar) {
        this.a = zgxVar;
    }

    public static void b(String str) {
        throw new IllegalStateException(str.concat(" is a required field").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final ee10 a(e58 e58Var) {
        ?? arrayList;
        Object fctVar;
        List<e58.a> dailyWeather = e58Var.getDailyWeather();
        if (dailyWeather != null) {
            arrayList = new ArrayList();
            for (e58.a aVar : dailyWeather) {
                try {
                    ect ectVar = gct.c;
                    fctVar = aVar != null ? c(aVar) : null;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                d58 d58Var = (d58) (fctVar instanceof fct ? null : fctVar);
                if (d58Var != null) {
                    arrayList.add(d58Var);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        return new ee10(arrayList);
    }

    public final d58 c(e58.a aVar) {
        if (aVar.getDateTime() == null) {
            b("dateTime");
            throw null;
        }
        if (aVar.getSecondsFromUtc() == null) {
            b("secondsFromUtc");
            throw null;
        }
        String dateTime = aVar.getDateTime();
        int iIntValue = aVar.getSecondsFromUtc().intValue();
        zgx zgxVar = this.a;
        ZonedDateTime zonedDateTimeB = zgx.b(zgxVar, dateTime, iIntValue);
        String dayOfTheWeek = aVar.getDayOfTheWeek();
        if (dayOfTheWeek == null) {
            b("dayOfTheWeek");
            throw null;
        }
        String iconCode = aVar.getIconCode();
        if (iconCode == null) {
            b("iconCode");
            throw null;
        }
        Integer maxTemperature = aVar.getMaxTemperature();
        mc4 mc4VarD = maxTemperature != null ? mc4.d(maxTemperature.intValue()) : null;
        if (mc4VarD == null) {
            b("maxTemperature");
            throw null;
        }
        double dF = mc4VarD.f();
        Integer minTemperature = aVar.getMinTemperature();
        mc4 mc4VarD2 = minTemperature != null ? mc4.d(minTemperature.intValue()) : null;
        if (mc4VarD2 == null) {
            b("minTemperature");
            throw null;
        }
        double dF2 = mc4VarD2.f();
        Integer currentTemperature = aVar.getCurrentTemperature();
        mc4 mc4VarD3 = currentTemperature != null ? mc4.d(currentTemperature.intValue()) : null;
        String sunriseTime = aVar.getSunriseTime();
        ZonedDateTime zonedDateTimeB2 = sunriseTime != null ? zgx.b(zgxVar, sunriseTime, aVar.getSecondsFromUtc().intValue()) : null;
        String sunsetTime = aVar.getSunsetTime();
        ZonedDateTime zonedDateTimeB3 = sunsetTime != null ? zgx.b(zgxVar, sunsetTime, aVar.getSecondsFromUtc().intValue()) : null;
        Integer precipChance = aVar.getPrecipChance();
        if (precipChance == null) {
            b("precipChance");
            throw null;
        }
        int iIntValue2 = precipChance.intValue();
        ayq ayqVar = byq.Companion;
        String precipType = aVar.getPrecipType();
        ayqVar.getClass();
        byq byqVarA = ayq.a(precipType);
        String weatherText = aVar.getWeatherText();
        if (weatherText == null) {
            b("weatherText");
            throw null;
        }
        xx20 xx20Var = yx20.Companion;
        String backgroundTheme = aVar.getBackgroundTheme();
        xx20Var.getClass();
        return new d58(zonedDateTimeB, dayOfTheWeek, iconCode, dF, dF2, mc4VarD3, zonedDateTimeB2, zonedDateTimeB3, iIntValue2, byqVarA, weatherText, xx20.a(backgroundTheme));
    }
}
