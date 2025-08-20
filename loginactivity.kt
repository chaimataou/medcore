import { Card, CardContent } from "@/components/ui/card"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Stethoscope } from "lucide-react"

export default function Login() {
  return (
    <div className="h-screen flex items-center justify-center bg-gradient-to-r from-teal-400 to-blue-500">
      <Card className="w-[380px] shadow-2xl rounded-2xl">
        <CardContent className="p-8">
          <div className="flex flex-col items-center mb-6">
            <Stethoscope className="w-14 h-14 text-teal-600" />
            <h1 className="text-2xl font-bold text-gray-800 mt-2">Se connecter</h1>
            <p className="text-gray-500 text-sm">Bienvenue à l'application médicale</p>
          </div>
          <form className="space-y-4">
            <Input type="email" placeholder="Email" className="rounded-xl" />
            <Input type="password" placeholder="Mot de passe" className="rounded-xl" />
            <Button className="w-full rounded-xl bg-teal-600 hover:bg-teal-700">
              Connexion
            </Button>
          </form>
        </CardContent>
      </Card>
    </div>
  )
}
