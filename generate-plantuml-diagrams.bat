@ECHO OFF
ECHO LOG: Generate Plantuml Diagrams
SET "exportFormat=svg"
SET "extra=-SdefaultFontSize=20"

for /r docs %%F in (*.puml) do (
    ECHO Processing file: %%F
    java -jar libs\plantuml-1.2023.1.jar %extra% -t%exportFormat% "%%F"
)

ECHO Finished
