package defpackage;

import android.os.Handler;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.core.rolling.RollingFileAppender;
import ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP;
import ch.qos.logback.core.rolling.TimeBasedRollingPolicy;
import ch.qos.logback.core.util.FileSize;
import java.nio.charset.Charset;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vwc extends rty {
    public final Handler d;
    public final Logger e;

    public vwc(twc twcVar) throws InterruptedException {
        String str = twcVar.a;
        Handler handler = twcVar.b;
        str.getClass();
        this.d = handler;
        this.e = LoggerFactory.getLogger((Class<?>) y.class);
        LoggerContext loggerContext = null;
        int i = 0;
        while (loggerContext == null && i < 10) {
            i++;
            ILoggerFactory iLoggerFactory = LoggerFactory.getILoggerFactory();
            if (iLoggerFactory instanceof LoggerContext) {
                loggerContext = (LoggerContext) iLoggerFactory;
                if (this.e instanceof SubstituteLogger) {
                    this.e = LoggerFactory.getLogger((Class<?>) y.class);
                }
            } else {
                Thread.sleep(((long) i) * 50);
            }
        }
        if (loggerContext != null) {
            String strConcat = str.concat("/logs");
            loggerContext.reset();
            RollingFileAppender rollingFileAppender = new RollingFileAppender();
            rollingFileAppender.setContext(loggerContext);
            rollingFileAppender.setAppend(true);
            rollingFileAppender.setFile(strConcat.concat("/AllTrails-latest.txt"));
            SizeAndTimeBasedFNATP sizeAndTimeBasedFNATP = new SizeAndTimeBasedFNATP();
            sizeAndTimeBasedFNATP.setContext(loggerContext);
            sizeAndTimeBasedFNATP.setMaxFileSize(new FileSize(8000000L));
            TimeBasedRollingPolicy timeBasedRollingPolicy = new TimeBasedRollingPolicy();
            timeBasedRollingPolicy.setContext(loggerContext);
            timeBasedRollingPolicy.setFileNamePattern(strConcat.concat("/AllTrails.%d{yyyy-MM-dd}.%i.txt"));
            timeBasedRollingPolicy.setMaxHistory(10);
            timeBasedRollingPolicy.setTimeBasedFileNamingAndTriggeringPolicy(sizeAndTimeBasedFNATP);
            timeBasedRollingPolicy.setParent(rollingFileAppender);
            timeBasedRollingPolicy.setCleanHistoryOnStart(true);
            timeBasedRollingPolicy.setTotalSizeCap(new FileSize(88000000L));
            timeBasedRollingPolicy.start();
            PatternLayoutEncoder patternLayoutEncoder = new PatternLayoutEncoder();
            patternLayoutEncoder.setContext(loggerContext);
            patternLayoutEncoder.setCharset(Charset.forName("UTF-8"));
            patternLayoutEncoder.setPattern("%date %level %msg%n");
            patternLayoutEncoder.start();
            rollingFileAppender.setRollingPolicy(timeBasedRollingPolicy);
            rollingFileAppender.setEncoder(patternLayoutEncoder);
            rollingFileAppender.start();
            Logger logger = LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);
            logger.getClass();
            ch.qos.logback.classic.Logger logger2 = (ch.qos.logback.classic.Logger) logger;
            logger2.setLevel(Level.TRACE);
            logger2.addAppender(rollingFileAppender);
        }
    }

    @Override // defpackage.tty
    public final void g(final int i, String str, final String str2, final Throwable th) {
        str2.getClass();
        if (a0t.a0(str)) {
            return;
        }
        final String strJ = u.j("[", Thread.currentThread().getName(), "] ", str);
        this.d.post(new Runnable() { // from class: uwc
            @Override // java.lang.Runnable
            public final void run() {
                Logger logger = this.e;
                String strB = d6e.B(strJ, ": ", str2);
                byte b = i;
                Throwable th2 = th;
                if (b == 2) {
                    logger.trace(strB, th2);
                    return;
                }
                if (b == 3) {
                    logger.debug(strB, th2);
                    return;
                }
                if (b == 4) {
                    logger.info(strB, th2);
                } else if (b == 5) {
                    logger.warn(strB, th2);
                } else {
                    if (b != 6) {
                        return;
                    }
                    logger.error(strB, th2);
                }
            }
        });
    }
}
