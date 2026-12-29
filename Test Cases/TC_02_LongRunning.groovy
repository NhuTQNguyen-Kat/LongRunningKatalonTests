import com.kms.katalon.core.util.KeywordUtil

KeywordUtil.logInfo("=== Starting TC_02_LongRunning ===")
KeywordUtil.logInfo("Sleeping for 240 seconds (4 minutes)...")

Thread.sleep(240000)

KeywordUtil.logInfo("=== TC_02_LongRunning complete ===")
