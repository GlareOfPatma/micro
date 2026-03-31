rootProject.name = "micro"

include(
    ":application",
    ":entrypoint"
)

file("adapters").listFiles()?.filter {
    it.isDirectory && it.name.endsWith("-adapter")
}?.forEach { dir ->
    include(":adapters:${dir.name}")
}