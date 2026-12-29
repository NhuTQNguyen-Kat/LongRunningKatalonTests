import com.kms.katalon.core.util.KeywordUtil

KeywordUtil.logInfo("=== Starting TC_04_LongRunning ===")
KeywordUtil.logInfo("Sleeping for 240 seconds (4 minutes)...")

Thread.sleep(240000)

KeywordUtil.logInfo("=== TC_04_LongRunning complete ===")
