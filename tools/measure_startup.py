"""Measure an installed debug build on a dedicated Android test device."""
import argparse
import json
import re
import statistics
import subprocess
import time


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--serial", required=True, help="Dedicated test device. The app will be restarted.")
    parser.add_argument("--adb", default="adb")
    parser.add_argument("--runs", type=int, default=5)
    parser.add_argument("--max-median-ms", type=int)
    args = parser.parse_args()
    if args.runs < 1:
        parser.error("--runs must be positive")
    package = "com.qazaqtour.app.debug"

    def shell(*command):
        return subprocess.check_output(
            [args.adb, "-s", args.serial, "shell", *command],
            timeout=180, encoding="utf-8", errors="replace"
        )

    times = []
    for _ in range(args.runs + 1):
        result = shell("am", "start", "-S", "-W", "-n", package + "/com.qazaqtour.app.MainActivity")
        duration = re.search(r"TotalTime:\s*(\d+)", result)
        if "Status: ok" not in result or not duration or (
            "LaunchState:" in result and "LaunchState: COLD" not in result
        ):
            raise RuntimeError(result)
        times.append(int(duration.group(1)))
        time.sleep(3)
    memory = shell("dumpsys", "meminfo", package)
    pss = re.search(r"TOTAL PSS:\s*(\d+)", memory)
    median = statistics.median(times[1:])
    print(json.dumps(dict(warmup_ms=times[0], cold_ms=times[1:], median_ms=median,
                          final_pss_kb=int(pss.group(1)) if pss else None)))
    if args.max_median_ms is not None and median > args.max_median_ms:
        raise SystemExit("Cold start exceeded the configured budget")


if __name__ == "__main__":
    main()
